package dev.cloudeko.iam;

import static dev.cloudeko.database.expression.Expression.column;
import static dev.cloudeko.database.expression.Expression.subtract;
import static dev.cloudeko.database.filter.Filter.and;
import static dev.cloudeko.database.filter.Filter.eq;
import static dev.cloudeko.database.filter.Filter.isNull;
import static dev.cloudeko.iam.database.RunningDatabase.TIMEOUT;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import com.google.crypto.tink.Aead;
import com.google.crypto.tink.KeysetHandle;
import com.google.crypto.tink.RegistryConfiguration;
import com.google.crypto.tink.aead.AeadConfig;
import com.google.crypto.tink.aead.PredefinedAeadParameters;
import com.google.protobuf.ByteString;
import dev.cloudeko.data.Backend;
import dev.cloudeko.data.Database;
import dev.cloudeko.data.Driver;
import dev.cloudeko.data.protobuf.ProtobufExtension;
import dev.cloudeko.database.UpdateQuery;
import dev.cloudeko.database.filter.Filter;
import dev.cloudeko.iam.access.v1.AccessGrpcClient;
import dev.cloudeko.iam.authentication.v1.AuthenticationGrpcClient;
import dev.cloudeko.iam.conformance.Transport;
import dev.cloudeko.iam.crypto.v1.CryptographyGrpcClient;
import dev.cloudeko.iam.database.RunningDatabase;
import dev.cloudeko.iam.schema.authentication.v1.Tables;
import dev.cloudeko.iam.schema.v1.SchemaGrpcClient;
import dev.cloudeko.iam.schema.v1.WriteDeclarationRequest;
import dev.cloudeko.iam.storage.DeclarationBackend;
import dev.cloudeko.iam.storage.ExchangeBackend;
import dev.cloudeko.iam.storage.FactorBackend;
import dev.cloudeko.iam.storage.KeyBackend;
import dev.cloudeko.iam.storage.SessionBackend;
import dev.cloudeko.openfga.OpenFgaService;
import dev.cloudeko.openfga.openfga.v1.OpenFGAServiceGrpcClient;
import io.vertx.core.Vertx;
import io.vertx.core.http.HttpServer;
import io.vertx.core.net.SocketAddress;
import io.vertx.grpc.client.GrpcClient;
import io.vertx.grpc.client.GrpcClientOptions;
import io.vertx.grpc.client.InvalidStatusException;
import io.vertx.grpc.common.GrpcStatus;
import io.vertx.grpc.eventbus.EventBusGrpcClient;
import io.vertx.grpc.eventbus.EventBusGrpcServer;
import io.vertx.grpc.server.GrpcServer;
import io.vertx.grpc.server.GrpcServerOptions;
import java.time.Duration;
import java.util.ArrayDeque;
import java.util.Deque;
import org.assertj.core.api.ThrowableAssert.ThrowingCallable;

public final class IamFixture implements AutoCloseable {

  public static final String ANNE = "iam.cloudeko.dev/Account:accounts/anne";
  public static final String BOB = "iam.cloudeko.dev/Account:accounts/bob";
  public static final String CAROL = "iam.cloudeko.dev/Account:accounts/carol";
  public static final String DAVE = "iam.cloudeko.dev/Account:accounts/dave";

  /**
   * The largest message over HTTP, which a plaintext of a mebibyte and its ciphertext fit in; gRPC on Vert.x takes
   * 256 KiB unless its options say more.
   */
  private static final int MAX_MESSAGE_BYTES = 16 << 20;

  public final RunningDatabase database;
  public final Vertx vertx;
  public final IamOptions options;
  public final OpenFGAServiceGrpcClient openFga;
  public final SchemaGrpcClient schema;
  public final AccessGrpcClient access;
  public final CryptographyGrpcClient cryptography;
  public final AuthenticationGrpcClient authentication;
  public final Iam service;
  public final FakeProvider provider;

  /** The servers and clients that the fixture opened, the last one first. */
  private final Deque<AutoCloseable> opened = new ArrayDeque<>();
  private final Database rows;

  public IamFixture(RunningDatabase database) throws Exception {
    this(database, Transport.EVENT_BUS);
  }

  /**
   * Starts Cloudeko IAM on a database, with its services on a transport. OpenFGA is on the event bus either way.
   */
  public IamFixture(RunningDatabase database, Transport transport) throws Exception {
    this.database = database;
    try {
      database.empty();
      vertx = database.vertx();
      Driver driver = database.driver();
      EventBusGrpcServer server = EventBusGrpcServer.server(vertx).await(TIMEOUT);
      opened.push(() -> server.close().await(TIMEOUT));
      EventBusGrpcClient client = EventBusGrpcClient.client(vertx).await(TIMEOUT);
      opened.push(() -> client.close().await(TIMEOUT));
      server.addService(OpenFgaService.create(vertx, database.pool(), driver));
      openFga = OpenFGAServiceGrpcClient.create(client);
      AeadConfig.register();
      Aead root = KeysetHandle.generateNew(PredefinedAeadParameters.AES256_GCM)
          .getPrimitive(RegistryConfiguration.get(), Aead.class);
      rows = Database.builder(database.pool(), driver).extension(new ProtobufExtension()).build();
      provider = FakeProvider.start(vertx);
      opened.push(provider::close);
      options = new IamOptions().setKeyOptions(new KeyOptions().setRoot(root))
          .setAuthenticationOptions(new AuthenticationOptions().setMacKey("keys/sessions")
              .setEncryptionKey("keys/factors").setAccessTokenKey("keys/access")
              .addProvider(new ProviderOptions().setName("oidc").setAuth(provider.openIdConnect(vertx))
                  .setRedirectUri("https://acme.dev/callback/oidc").addScope("openid").addScope("email"))
              .addProvider(new ProviderOptions().setName("oauth").setAuth(provider.oauth(vertx))
                  .setRedirectUri("https://acme.dev/callback/oauth"))
              .setRelyingPartyOptions(new RelyingPartyOptions().setId("acme.dev").setName("Acme")
                  .addOrigin("https://acme.dev"))
              .setIssuer("Acme").setMaxAnswers(3).setArgon2Options(new Argon2Options().setMemory(1024)
                  .setIterations(1).setParallelism(1)));
      Iam iam = Iam.iam(vertx, database.pool(), driver, openFga, options);
      if (transport == Transport.HTTP) {
        GrpcServer grpc = GrpcServer.server(vertx, new GrpcServerOptions().setMaxMessageSize(MAX_MESSAGE_BYTES));
        service = iam.bind(grpc);
        HttpServer http = vertx.createHttpServer().requestHandler(grpc).listen(0, "localhost").await(TIMEOUT);
        opened.push(() -> http.close().await(TIMEOUT));
        GrpcClient httpClient = GrpcClient.client(vertx,
            new GrpcClientOptions().setMaxMessageSize(MAX_MESSAGE_BYTES));
        opened.push(() -> httpClient.close().await(TIMEOUT));
        SocketAddress address = SocketAddress.inetSocketAddress(http.actualPort(), "localhost");
        schema = SchemaGrpcClient.create(httpClient, address);
        access = AccessGrpcClient.create(httpClient, address);
        cryptography = CryptographyGrpcClient.create(httpClient, address);
        authentication = AuthenticationGrpcClient.create(httpClient, address);
      } else {
        service = iam.bind(server);
        schema = SchemaGrpcClient.create(client);
        access = AccessGrpcClient.create(client);
        cryptography = CryptographyGrpcClient.create(client);
        authentication = AuthenticationGrpcClient.create(client);
      }
      schema.writeDeclaration(WriteDeclarationRequest.newBuilder().setDeclaration(Acme.declaration()).build())
          .await(TIMEOUT);
    } catch (Throwable failure) {
      try {
        close();
      } catch (Exception closing) {
        failure.addSuppressed(closing);
      }
      throw failure;
    }
  }

  /**
   * Makes a session, an exchange, a key or the password of an account older, as if the time went on: it moves the times
   * of its row back. The database is Cloudeko IAM's clock, so a test changes the rows, not the time.
   *
   * @param name the name of the session, exchange, key or account
   * @param by how much older
   */
  public void older(String name, Duration by) throws Exception {
    if (name.startsWith("sessions/")) {
      older(new SessionBackend(rows), eq("name", name), by, "create_time", "expire_time", "idle_expire_time");
    } else if (name.startsWith("exchanges/")) {
      older(new ExchangeBackend(rows), eq("id", name.substring("exchanges/".length())), by, "expire_time",
          "nonce_expire_time");
    } else if (name.startsWith("keys/")) {
      older(new KeyBackend(rows), eq("name", name), by, "create_time", "next_rotation_time");
    } else if (name.startsWith("accounts/")) {
      older(new FactorBackend(rows), activePassword(name), by, "expire_time");
    } else {
      throw new IllegalArgumentException("Iam keeps no times of " + name);
    }
  }

  /**
   * Makes the declaration of an id older, as {@link #older(String, Duration)} does.
   */
  public void olderDeclaration(String id, Duration by) throws Exception {
    older(new DeclarationBackend(rows), eq("id", id), by, "create_time");
  }

  /**
   * Gives the stored hash of the password of an account, as a PHC string.
   */
  public String passwordHash(String account) throws Exception {
    FactorBackend factors = new FactorBackend(rows);
    return factors.list(factors.query().where(activePassword(account))).await(TIMEOUT).getFirst().getSecret()
        .toStringUtf8();
  }

  /**
   * Writes a hash over that of the password of an account.
   */
  public void storePasswordHash(String account, String encoded) throws Exception {
    FactorBackend factors = new FactorBackend(rows);
    factors.execute(factors.update().set("secret", ByteString.copyFromUtf8(encoded)).where(activePassword(account)))
        .await(TIMEOUT);
  }

  private static Filter activePassword(String account) {
    return and(eq("parent", account), eq("kind", Tables.Factor.Kind.PASSWORD), eq("state",
        Tables.Factor.State.ACTIVE), isNull("delete_time"));
  }

  /**
   * Deletes every declaration, as if Cloudeko IAM had none yet.
   */
  public void forgetDeclarations() throws Exception {
    DeclarationBackend declarations = new DeclarationBackend(rows);
    declarations.execute(declarations.delete().all()).await(TIMEOUT);
  }

  private static void older(Backend<?, ?> backend, Filter row, Duration by, String... times) throws Exception {
    UpdateQuery update = backend.update();
    for (String time : times) {
      update = update.set(time, subtract(column(time), by));
    }
    backend.execute(update.where(row)).await(TIMEOUT);
  }

  public static GrpcStatus status(ThrowingCallable call) {
    GrpcStatus[] status = new GrpcStatus[1];
    assertThatThrownBy(call).isInstanceOfSatisfying(InvalidStatusException.class,
        failure -> status[0] = failure.actualStatus());
    return status[0];
  }

  /**
   * Closes every server and client that the fixture opened, the last one first, even when one of them fails to close.
   *
   * @throws Exception the first failure to close, with the later ones suppressed
   */
  @Override
  public void close() throws Exception {
    Exception failure = null;
    while (!opened.isEmpty()) {
      try {
        opened.pop().close();
      } catch (Exception closing) {
        if (failure == null) {
          failure = closing;
        } else {
          failure.addSuppressed(closing);
        }
      }
    }
    if (failure != null) {
      throw failure;
    }
  }
}

package dev.cloudeko.iam.conformance.condition;

import static dev.cloudeko.iam.database.RunningDatabase.TIMEOUT;

import dev.cloudeko.iam.Acme;
import dev.cloudeko.iam.conformance.Condition;
import dev.cloudeko.iam.conformance.Environment;
import dev.cloudeko.iam.conformance.Value;
import dev.cloudeko.iam.schema.v1.WriteDeclarationRequest;
import dev.cloudeko.iam.schema.v1.WriteDeclarationResponse;
import dev.cloudeko.openfga.openfga.v1.OpenFGAServiceGrpcClient;
import dev.cloudeko.openfga.openfga.v1.WriteAuthorizationModelRequest;
import io.vertx.core.Future;
import io.vertx.core.Handler;
import io.vertx.core.Promise;
import io.vertx.core.buffer.Buffer;
import io.vertx.core.eventbus.DeliveryContext;
import io.vertx.core.eventbus.EventBus;
import java.util.concurrent.atomic.AtomicReference;

/**
 * Writes the Acme declaration, and writes another one completely while the first waits to send its model to OpenFGA. It
 * leaves the id of the other one, and the id of the store that the first writes its model to.
 */
public record WriteDeclarationDuringAnother() implements Condition {

  private static final String METHOD = OpenFGAServiceGrpcClient.WriteAuthorizationModel.methodName();

  @Override
  public void evaluate(Environment environment) throws Exception {
    WriteDeclarationRequest request = WriteDeclarationRequest.newBuilder().setDeclaration(Acme.declaration()).build();
    AtomicReference<Buffer> model = new AtomicReference<>();
    Promise<WriteDeclarationResponse> other = Promise.promise();
    Handler<DeliveryContext<Buffer>> pause = context -> {
      if (METHOD.equals(context.message().headers().get("grpc-stream-method-name"))
          && model.compareAndSet(null, context.message().body())) {
        environment.iam().schema.writeDeclaration(request).onComplete(other).onComplete(ignored -> context.next());
      } else {
        context.next();
      }
    };
    EventBus eventBus = environment.iam().vertx.eventBus().addOutboundInterceptor(pause);
    try {
      Future<WriteDeclarationResponse> write = environment.iam().schema.writeDeclaration(request);
      environment.put(Value.DECLARATION_ID, other.future().await(TIMEOUT).getId());
      environment.put(Value.STORE_ID, WriteAuthorizationModelRequest.parseFrom(model.get().getBytes()).getStoreId());
      write.await(TIMEOUT);
    } finally {
      eventBus.removeOutboundInterceptor(pause);
    }
  }
}

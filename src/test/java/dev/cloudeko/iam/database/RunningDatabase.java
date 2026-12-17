package dev.cloudeko.iam.database;

import dev.cloudeko.data.Backend;
import dev.cloudeko.data.Database;
import dev.cloudeko.data.Driver;
import dev.cloudeko.data.protobuf.ProtobufExtension;
import dev.cloudeko.data.sqlserver.SqlServerDriver;
import dev.cloudeko.iam.storage.AccountBackend;
import dev.cloudeko.iam.storage.DeclarationBackend;
import dev.cloudeko.iam.storage.ExchangeBackend;
import dev.cloudeko.iam.storage.FactorBackend;
import dev.cloudeko.iam.storage.IdentifierBackend;
import dev.cloudeko.iam.storage.KeyBackend;
import dev.cloudeko.iam.storage.KeyVersionBackend;
import dev.cloudeko.iam.storage.NodeBackend;
import dev.cloudeko.iam.storage.SessionBackend;
import io.vertx.core.Vertx;
import io.vertx.sqlclient.Pool;
import java.time.Duration;
import java.util.List;
import java.util.concurrent.TimeoutException;

public record RunningDatabase(Vertx vertx, Pool pool, Driver driver) implements AutoCloseable {

  public static final Duration TIMEOUT = Duration.ofSeconds(30);

  /**
   * Deletes the rows of Cloudeko IAM's tables, children first. The rows of OpenFGA stay: each test writes its declaration
   * into a store of its own, which the rows of another store do not reach.
   */
  public void empty() throws TimeoutException {
    Database rows = Database.builder(pool, driver).extension(new ProtobufExtension()).build();
    NodeBackend nodes = new NodeBackend(rows);
    nodes.execute(nodes.update().set("parent", null).all()).await(TIMEOUT);
    for (Backend<?, ?> backend : List.<Backend<?, ?>> of(new SessionBackend(rows), new FactorBackend(rows),
        new IdentifierBackend(rows), new ExchangeBackend(rows), new AccountBackend(rows), new KeyVersionBackend(rows),
        new KeyBackend(rows), new DeclarationBackend(rows), nodes)) {
      backend.execute(backend.delete().all()).await(TIMEOUT);
    }
  }

  /**
   * Renames a table, so that Cloudeko IAM cannot read it. Cloudeko Data writes rows, not tables, so this is SQL.
   */
  public void rename(String table, String to) throws TimeoutException {
    pool.query(driver instanceof SqlServerDriver
        ? "EXEC sp_rename '" + table + "', '" + to + "'"
        : "ALTER TABLE " + table + " RENAME TO " + to).execute().await(TIMEOUT);
  }

  @Override
  public void close() throws TimeoutException {
    pool.close().await(TIMEOUT);
    vertx.close().await(TIMEOUT);
  }
}

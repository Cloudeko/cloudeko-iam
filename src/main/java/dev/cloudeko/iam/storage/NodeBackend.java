package dev.cloudeko.iam.storage;

import static dev.cloudeko.database.filter.Filter.eq;

import dev.cloudeko.data.Backend;
import dev.cloudeko.data.Database;
import dev.cloudeko.iam.schema.declaration.v1.Tables;
import io.vertx.core.Future;

/**
 * The rows of the resources that Cloudeko IAM knows, in the table {@code iam_node}, by name: the type of each, and the
 * resource that it is under. The database refuses to delete the row of a resource that rows are under, and deletes
 * the rows of a key or an account with the row of its resource.
 *
 * @param database the database of Cloudeko IAM's tables
 */
public record NodeBackend(Database database) implements Backend<Tables.Node, String> {

  @Override
  public Tables.Node prototype() {
    return Tables.Node.getDefaultInstance();
  }

  /**
   * Tells whether resources are under a resource.
   *
   * @param parent the name of the resource, such as {@code acme.dev/Organization:organizations/acme}
   * @return whether a row names it as its parent
   */
  public Future<Boolean> occupied(String parent) {
    return exists(query().where(eq("parent", parent)));
  }

  /**
   * Tells whether resources of a type are known.
   *
   * @param type the name of the type, such as {@code acme.dev/Project}
   * @return whether a row has the type
   */
  public Future<Boolean> holds(String type) {
    return exists(query().where(eq("type", type)));
  }
}

package dev.cloudeko.iam.storage;

import static dev.cloudeko.database.filter.Filter.notExists;

import dev.cloudeko.data.Backend;
import dev.cloudeko.data.Database;
import dev.cloudeko.iam.schema.declaration.v1.Tables;
import io.vertx.core.Future;
import java.util.Optional;

/**
 * The rows of declarations, in the table {@code iam_declaration}, each with the store of grants and the
 * authorization model that it wrote. The database refuses a row on a declaration that another row is written on
 * already, with {@link dev.cloudeko.data.DuplicateKeyException}.
 *
 * @param database the database of Cloudeko IAM's tables
 */
public record DeclarationBackend(Database database) implements Backend<Tables.Declaration, String> {

  @Override
  public Tables.Declaration prototype() {
    return Tables.Declaration.getDefaultInstance();
  }

  /**
   * Reads the latest declaration, which is the one that no other is written on. The time of a declaration does not
   * matter, because a clock can be set back.
   *
   * @return the declaration, or empty before the first
   */
  public Future<Optional<Tables.Declaration>> latest() {
    return first(query().where(notExists(query().on("previous_id", "id"))));
  }
}

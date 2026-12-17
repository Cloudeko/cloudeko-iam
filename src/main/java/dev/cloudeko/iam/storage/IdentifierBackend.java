package dev.cloudeko.iam.storage;

import dev.cloudeko.data.Database;
import dev.cloudeko.iam.schema.authentication.v1.Tables;

/**
 * The rows of identifiers, in the table {@code iam_identifier}, each under its account.
 *
 * @param database the database of Cloudeko IAM's tables
 */
public record IdentifierBackend(Database database) implements ResourceBackend<Tables.Identifier> {

  @Override
  public Tables.Identifier prototype() {
    return Tables.Identifier.getDefaultInstance();
  }
}

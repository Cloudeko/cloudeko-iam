package dev.cloudeko.iam.storage;

import dev.cloudeko.data.Database;
import dev.cloudeko.iam.schema.authentication.v1.Tables;

/**
 * The rows of accounts, in the table {@code iam_account}. The database deletes the row of an account with its
 * node, and the rows of its identifiers, factors, sessions and exchanges with it.
 *
 * @param database the database of Cloudeko IAM's tables
 */
public record AccountBackend(Database database) implements ResourceBackend<Tables.Account> {

  @Override
  public Tables.Account prototype() {
    return Tables.Account.getDefaultInstance();
  }
}

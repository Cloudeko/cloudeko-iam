package dev.cloudeko.iam.storage;

import dev.cloudeko.data.Database;
import dev.cloudeko.iam.schema.keys.v1.Tables;

/**
 * The rows of key versions, in the table {@code iam_key_version}, each under its key, with its material sealed by
 * the root key.
 *
 * @param database the database of Cloudeko IAM's tables
 */
public record KeyVersionBackend(Database database) implements ResourceBackend<Tables.KeyVersion> {

  @Override
  public Tables.KeyVersion prototype() {
    return Tables.KeyVersion.getDefaultInstance();
  }
}

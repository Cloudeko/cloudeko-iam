package dev.cloudeko.iam.conformance.condition;

import dev.cloudeko.iam.conformance.Condition;
import dev.cloudeko.iam.conformance.Environment;

/**
 * Renames a table of the database, so that Cloudeko IAM cannot read it.
 */
public record RenameTable(String table, String to) implements Condition {

  @Override
  public void evaluate(Environment environment) throws Exception {
    environment.iam().database.rename(table, to);
  }
}

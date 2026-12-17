package dev.cloudeko.iam.conformance.condition;

import dev.cloudeko.iam.conformance.Condition;
import dev.cloudeko.iam.conformance.Environment;
import dev.cloudeko.iam.conformance.Value;
import java.time.Duration;

/**
 * Makes the last declaration read older, as if the time went on: the database is Cloudeko IAM's clock, so it moves the time
 * of its row back.
 */
public record MakeDeclarationOlder(Duration by) implements Condition {

  @Override
  public void evaluate(Environment environment) throws Exception {
    environment.iam().olderDeclaration(environment.get(Value.DECLARATION).getId(), by);
  }
}

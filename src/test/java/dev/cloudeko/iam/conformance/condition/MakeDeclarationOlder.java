package dev.cloudeko.iam.conformance.condition;

import dev.cloudeko.iam.conformance.Condition;
import dev.cloudeko.iam.conformance.Environment;
import dev.cloudeko.iam.conformance.Value;
import java.time.Duration;

/**
 * Makes the last declaration read older, or newer with a negative duration, as if the clock was changed. The database is
 * Cloudeko IAM's clock, so it moves the time of its row.
 */
public record MakeDeclarationOlder(Duration by) implements Condition {

  @Override
  public void evaluate(Environment environment) throws Exception {
    environment.iam().olderDeclaration(environment.get(Value.DECLARATION).getId(), by);
  }
}

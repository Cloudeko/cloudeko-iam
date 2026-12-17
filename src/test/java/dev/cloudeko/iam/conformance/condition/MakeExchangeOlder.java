package dev.cloudeko.iam.conformance.condition;

import dev.cloudeko.iam.conformance.Condition;
import dev.cloudeko.iam.conformance.Environment;
import dev.cloudeko.iam.conformance.Value;
import java.time.Duration;

/**
 * Makes the last exchange older, as if the time went on: the database is Cloudeko IAM's clock, so it moves the times of the
 * exchange's row back.
 */
public record MakeExchangeOlder(Duration by) implements Condition {

  @Override
  public void evaluate(Environment environment) throws Exception {
    environment.iam().older(environment.get(Value.EXCHANGE).getName(), by);
  }
}

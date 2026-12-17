package dev.cloudeko.iam.conformance.condition;

import dev.cloudeko.iam.conformance.Condition;
import dev.cloudeko.iam.conformance.Environment;
import java.time.Duration;

/**
 * Makes the resource of a name older, as if the time went on: the database is Cloudeko IAM's clock, so it moves the times
 * of the resource's row back.
 */
public record MakeResourceOlder(String name, Duration by) implements Condition {

  @Override
  public void evaluate(Environment environment) throws Exception {
    environment.iam().older(name, by);
  }
}

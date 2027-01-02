package dev.cloudeko.iam.conformance.condition;

import dev.cloudeko.iam.conformance.Condition;
import dev.cloudeko.iam.conformance.Environment;
import java.time.Duration;

/**
 * Moves the expiry of an expired password of an account to a later time, or with a negative duration to an earlier time.
 */
public record MovePasswordExpiry(String account, Duration by) implements Condition {

  @Override
  public void evaluate(Environment environment) throws Exception {
    environment.iam().older(account, by.negated());
  }
}

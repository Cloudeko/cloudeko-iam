package dev.cloudeko.iam.conformance.condition;

import static org.assertj.core.api.Assertions.assertThat;

import dev.cloudeko.iam.conformance.Condition;
import dev.cloudeko.iam.conformance.Environment;
import dev.cloudeko.iam.conformance.Value;

/**
 * Checks that the handlers of sessions heard of no issued session.
 */
public record ExpectNoSessionIssue() implements Condition {

  @Override
  public void evaluate(Environment environment) {
    assertThat(environment.get(Value.SESSION_ISSUES)).as("issued").isEmpty();
  }
}

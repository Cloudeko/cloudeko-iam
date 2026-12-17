package dev.cloudeko.iam.conformance.condition;

import static org.assertj.core.api.Assertions.assertThat;

import dev.cloudeko.iam.conformance.Condition;
import dev.cloudeko.iam.conformance.Environment;
import dev.cloudeko.iam.conformance.Value;

/**
 * Checks the answer of the last check.
 */
public record ExpectCheckAnswer(boolean allowed) implements Condition {

  @Override
  public void evaluate(Environment environment) {
    assertThat(environment.get(Value.ALLOWED)).isEqualTo(allowed);
  }
}

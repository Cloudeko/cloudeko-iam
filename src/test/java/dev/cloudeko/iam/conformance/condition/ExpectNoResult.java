package dev.cloudeko.iam.conformance.condition;

import static org.assertj.core.api.Assertions.assertThat;

import dev.cloudeko.iam.conformance.Condition;
import dev.cloudeko.iam.conformance.Environment;
import dev.cloudeko.iam.conformance.Value;

/**
 * Checks that the last exchange is not done.
 */
public record ExpectNoResult() implements Condition {

  @Override
  public void evaluate(Environment environment) {
    assertThat(environment.get(Value.EXCHANGE).hasResult()).isFalse();
  }
}

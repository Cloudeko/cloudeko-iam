package dev.cloudeko.iam.conformance.condition;

import static org.assertj.core.api.Assertions.assertThat;

import dev.cloudeko.iam.conformance.Condition;
import dev.cloudeko.iam.conformance.Environment;

/**
 * Checks how the stored hash of the password of an account starts, which names its algorithm and cost.
 */
public record ExpectPasswordHash(String account, String start) implements Condition {

  @Override
  public void evaluate(Environment environment) throws Exception {
    assertThat(environment.iam().passwordHash(account)).startsWith(start);
  }
}

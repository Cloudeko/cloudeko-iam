package dev.cloudeko.iam.conformance.condition;

import static org.assertj.core.api.Assertions.assertThat;

import dev.cloudeko.iam.conformance.Condition;
import dev.cloudeko.iam.conformance.Environment;
import dev.cloudeko.iam.conformance.Value;

/**
 * Checks that the last exchange marked its identifier verified.
 */
public record ExpectAddressVerification() implements Condition {

  @Override
  public void evaluate(Environment environment) {
    assertThat(environment.get(Value.EXCHANGE).getResult().getIdentifiers(0).getVerified()).isTrue();
  }
}

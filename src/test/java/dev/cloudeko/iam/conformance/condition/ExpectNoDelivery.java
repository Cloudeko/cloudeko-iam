package dev.cloudeko.iam.conformance.condition;

import static org.assertj.core.api.Assertions.assertThat;

import dev.cloudeko.iam.conformance.Condition;
import dev.cloudeko.iam.conformance.Environment;
import dev.cloudeko.iam.conformance.Value;

/**
 * Checks that the last start or answer of an exchange sent no code.
 */
public record ExpectNoDelivery() implements Condition {

  @Override
  public void evaluate(Environment environment) {
    assertThat(environment.sent()).as("the codes sent").isEmpty();
    assertThat(environment.get(Value.EXCHANGE).getDeliveriesList()).as("the codes in the response").isEmpty();
  }
}

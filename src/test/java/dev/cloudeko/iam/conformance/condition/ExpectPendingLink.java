package dev.cloudeko.iam.conformance.condition;

import static org.assertj.core.api.Assertions.assertThat;

import dev.cloudeko.iam.authentication.v1.Exchange;
import dev.cloudeko.iam.conformance.Condition;
import dev.cloudeko.iam.conformance.Environment;
import dev.cloudeko.iam.conformance.Value;

/**
 * Checks that the last exchange is not done, and names the provider account of an email that it links once the next
 * answer meets the stage.
 */
public record ExpectPendingLink(String email) implements Condition {

  @Override
  public void evaluate(Environment environment) {
    Exchange exchange = environment.get(Value.EXCHANGE);
    assertThat(exchange.hasResult()).as("done").isFalse();
    assertThat(exchange.getProviderAccount().getEmail()).as("email").isEqualTo(email);
  }
}

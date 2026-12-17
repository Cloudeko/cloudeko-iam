package dev.cloudeko.iam.conformance.condition;

import static org.assertj.core.api.Assertions.assertThat;

import dev.cloudeko.iam.authentication.v1.Exchange;
import dev.cloudeko.iam.conformance.Condition;
import dev.cloudeko.iam.conformance.Environment;
import dev.cloudeko.iam.conformance.Value;

/**
 * Checks that the last exchange is done with a result that holds no session and nothing issued.
 */
public record ExpectEmptyResult() implements Condition {

  @Override
  public void evaluate(Environment environment) {
    Exchange exchange = environment.get(Value.EXCHANGE);
    assertThat(exchange.hasResult()).as("done").isTrue();
    assertThat(exchange.getResult().getSessionsCount()).as("sessions").isZero();
    assertThat(exchange.getResult().getIssuedCount()).as("issued").isZero();
  }
}

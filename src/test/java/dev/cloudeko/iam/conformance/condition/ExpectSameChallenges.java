package dev.cloudeko.iam.conformance.condition;

import static org.assertj.core.api.Assertions.assertThat;

import dev.cloudeko.iam.authentication.v1.Challenge;
import dev.cloudeko.iam.authentication.v1.Exchange;
import dev.cloudeko.iam.conformance.Condition;
import dev.cloudeko.iam.conformance.Environment;
import dev.cloudeko.iam.conformance.Value;

/**
 * Checks that the last exchange takes the same answers as an exchange kept aside.
 */
public record ExpectSameChallenges(Value<Exchange> other) implements Condition {

  @Override
  public void evaluate(Environment environment) {
    assertThat(environment.get(Value.EXCHANGE).getChallengesList()).extracting(Challenge::getMethod).isEqualTo(
        environment.get(other).getChallengesList().stream().map(Challenge::getMethod).toList());
  }
}

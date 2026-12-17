package dev.cloudeko.iam.conformance.condition;

import static org.assertj.core.api.Assertions.assertThat;

import dev.cloudeko.iam.conformance.Condition;
import dev.cloudeko.iam.conformance.Environment;
import dev.cloudeko.iam.conformance.Value;

/**
 * Checks that the last verification verified a token with a claim of a text.
 */
public record ExpectClaim(String name, String text) implements Condition {

  @Override
  public void evaluate(Environment environment) {
    assertThat(environment.get(Value.VERIFICATION).getVerified().getClaims().getFieldsOrThrow(name)
        .getStringValue()).isEqualTo(text);
  }
}

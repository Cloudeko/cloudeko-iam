package dev.cloudeko.iam.conformance.condition;

import static org.assertj.core.api.Assertions.assertThat;

import dev.cloudeko.iam.authentication.v1.Factor;
import dev.cloudeko.iam.conformance.Condition;
import dev.cloudeko.iam.conformance.Environment;
import dev.cloudeko.iam.conformance.Value;

/**
 * Checks that the result of the last exchange names one factor, of a kind and an account.
 */
public record ExpectFactorResult(Factor.Kind kind, String account) implements Condition {

  @Override
  public void evaluate(Environment environment) {
    assertThat(environment.get(Value.EXCHANGE).getResult().getFactorsList()).singleElement().satisfies(factor -> {
      assertThat(factor.getKind()).as("kind").isEqualTo(kind);
      assertThat(factor.getAccount()).as("account").isEqualTo(account);
    });
  }
}

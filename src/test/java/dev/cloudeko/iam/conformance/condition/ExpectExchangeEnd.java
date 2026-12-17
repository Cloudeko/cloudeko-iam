package dev.cloudeko.iam.conformance.condition;

import static org.assertj.core.api.Assertions.assertThat;

import dev.cloudeko.iam.conformance.Condition;
import dev.cloudeko.iam.conformance.Environment;
import dev.cloudeko.iam.conformance.Value;

/**
 * Checks that the interceptor saw one end of an exchange of a definition and an account.
 */
public record ExpectExchangeEnd(String definition, String account) implements Condition {

  @Override
  public void evaluate(Environment environment) {
    assertThat(environment.get(Value.INTERCEPTIONS)).singleElement().satisfies(context -> {
      assertThat(context.definition()).as("definition").isEqualTo(definition);
      assertThat(context.account()).as("account").contains(account);
    });
  }
}

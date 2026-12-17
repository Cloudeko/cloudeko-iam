package dev.cloudeko.iam.conformance.condition;

import static org.assertj.core.api.Assertions.assertThat;

import dev.cloudeko.iam.authentication.v1.Identifier;
import dev.cloudeko.iam.conformance.Condition;
import dev.cloudeko.iam.conformance.Environment;
import dev.cloudeko.iam.conformance.Value;
import java.util.List;

/**
 * Checks the values of the identifiers of the last list.
 */
public record ExpectIdentifierValues(List<String> values) implements Condition {

  @Override
  public void evaluate(Environment environment) {
    assertThat(environment.get(Value.IDENTIFIERS)).extracting(Identifier::getValue).containsExactlyElementsOf(
        values);
  }
}

package dev.cloudeko.iam.conformance.condition;

import static org.assertj.core.api.Assertions.assertThat;

import dev.cloudeko.iam.conformance.Condition;
import dev.cloudeko.iam.conformance.Environment;
import dev.cloudeko.iam.conformance.Value;
import java.util.List;

/**
 * Checks the grants of the last list, as relation and grantee, sorted.
 */
public record ExpectGrants(List<String> grants) implements Condition {

  @Override
  public void evaluate(Environment environment) {
    assertThat(environment.get(Value.GRANTS)).containsExactlyElementsOf(grants);
  }
}

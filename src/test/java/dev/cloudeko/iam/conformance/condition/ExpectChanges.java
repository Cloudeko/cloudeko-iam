package dev.cloudeko.iam.conformance.condition;

import static org.assertj.core.api.Assertions.assertThat;

import dev.cloudeko.iam.conformance.Condition;
import dev.cloudeko.iam.conformance.Environment;
import dev.cloudeko.iam.conformance.Value;
import java.util.List;

/**
 * Checks the changes of the last list, in order.
 */
public record ExpectChanges(List<String> changes) implements Condition {

  @Override
  public void evaluate(Environment environment) {
    assertThat(environment.get(Value.CHANGES)).containsExactlyElementsOf(changes);
  }
}

package dev.cloudeko.iam.conformance.condition;

import static org.assertj.core.api.Assertions.assertThat;

import dev.cloudeko.iam.conformance.Condition;
import dev.cloudeko.iam.conformance.Environment;
import dev.cloudeko.iam.conformance.Value;
import java.util.List;

/**
 * Checks the names that a handler kept, in order.
 */
public record ExpectNames(Value<List<String>> kept, List<String> names) implements Condition {

  @Override
  public void evaluate(Environment environment) {
    assertThat(environment.get(kept)).containsExactlyElementsOf(names);
  }
}

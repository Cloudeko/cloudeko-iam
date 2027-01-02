package dev.cloudeko.iam.conformance.condition;

import static org.assertj.core.api.Assertions.assertThat;

import dev.cloudeko.iam.conformance.Condition;
import dev.cloudeko.iam.conformance.Environment;
import dev.cloudeko.iam.conformance.Value;
import java.util.Map;

/**
 * Checks the labels of the last session read, and of the last principal.
 */
public record ExpectSessionLabels(Map<String, String> labels) implements Condition {

  @Override
  public void evaluate(Environment environment) {
    assertThat(environment.get(Value.SESSION_READ).getLabelsMap()).as("session").isEqualTo(labels);
    assertThat(environment.get(Value.PRINCIPAL).getSessionLabelsMap()).as("principal").isEqualTo(labels);
  }
}

package dev.cloudeko.iam.conformance.condition;

import static org.assertj.core.api.Assertions.assertThat;

import dev.cloudeko.iam.conformance.Condition;
import dev.cloudeko.iam.conformance.Environment;
import dev.cloudeko.iam.conformance.Value;
import java.util.List;

/**
 * Checks the subjects of the last list, sorted.
 */
public record ExpectSubjects(List<String> subjects) implements Condition {

  @Override
  public void evaluate(Environment environment) {
    assertThat(environment.get(Value.SUBJECTS)).containsExactlyElementsOf(subjects.stream().sorted().toList());
  }
}

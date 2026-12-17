package dev.cloudeko.iam.conformance.condition;

import static org.assertj.core.api.Assertions.assertThat;

import dev.cloudeko.iam.conformance.Condition;
import dev.cloudeko.iam.conformance.Environment;
import dev.cloudeko.iam.conformance.Value;
import java.util.HashSet;
import java.util.List;

/**
 * Checks that the last enrolment issued a number of recovery codes, each different.
 */
public record ExpectRecoveryCodes(int count) implements Condition {

  @Override
  public void evaluate(Environment environment) {
    List<String> codes = environment.get(Value.RECOVERY_CODES);
    assertThat(codes).hasSize(count);
    assertThat(new HashSet<>(codes)).as("the different codes").hasSize(count);
  }
}

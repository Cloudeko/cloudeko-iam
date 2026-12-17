package dev.cloudeko.iam.conformance.condition;

import static org.assertj.core.api.Assertions.assertThat;

import dev.cloudeko.iam.conformance.Condition;
import dev.cloudeko.iam.conformance.Environment;
import dev.cloudeko.iam.conformance.Value;

/**
 * Checks the primary version of the last key.
 */
public record ExpectPrimaryVersion(String version) implements Condition {

  @Override
  public void evaluate(Environment environment) {
    assertThat(environment.get(Value.KEY).getPrimaryVersion()).isEqualTo(version);
  }
}

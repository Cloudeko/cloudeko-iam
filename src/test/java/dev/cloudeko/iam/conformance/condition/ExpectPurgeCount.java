package dev.cloudeko.iam.conformance.condition;

import static org.assertj.core.api.Assertions.assertThat;

import dev.cloudeko.iam.conformance.Condition;
import dev.cloudeko.iam.conformance.Environment;
import dev.cloudeko.iam.conformance.Value;

/**
 * Checks how many rows the last purge deleted.
 */
public record ExpectPurgeCount(long count) implements Condition {

  @Override
  public void evaluate(Environment environment) {
    assertThat(environment.get(Value.PURGE_COUNT)).isEqualTo(count);
  }
}

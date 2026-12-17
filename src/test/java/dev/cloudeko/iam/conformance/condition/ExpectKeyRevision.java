package dev.cloudeko.iam.conformance.condition;

import static org.assertj.core.api.Assertions.assertThat;

import dev.cloudeko.iam.conformance.Condition;
import dev.cloudeko.iam.conformance.Environment;
import dev.cloudeko.iam.conformance.Value;
import dev.cloudeko.iam.crypto.v1.Key;

/**
 * Checks that the last key is a number of revisions after a key kept aside.
 */
public record ExpectKeyRevision(Value<Key> from, long later) implements Condition {

  @Override
  public void evaluate(Environment environment) {
    assertThat(environment.get(Value.KEY).getRevision()).isEqualTo(environment.get(from).getRevision() + later);
  }
}

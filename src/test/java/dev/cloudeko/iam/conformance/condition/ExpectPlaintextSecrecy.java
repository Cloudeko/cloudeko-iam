package dev.cloudeko.iam.conformance.condition;

import static org.assertj.core.api.Assertions.assertThat;

import dev.cloudeko.iam.conformance.Condition;
import dev.cloudeko.iam.conformance.Environment;
import dev.cloudeko.iam.conformance.Value;

/**
 * Checks that the ciphertext of the last encryption does not show a part of its plaintext.
 */
public record ExpectPlaintextSecrecy(String part) implements Condition {

  @Override
  public void evaluate(Environment environment) {
    assertThat(environment.get(Value.CIPHERTEXT).toStringUtf8()).doesNotContain(part);
  }
}

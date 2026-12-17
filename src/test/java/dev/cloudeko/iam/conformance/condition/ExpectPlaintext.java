package dev.cloudeko.iam.conformance.condition;

import static org.assertj.core.api.Assertions.assertThat;

import dev.cloudeko.iam.conformance.Condition;
import dev.cloudeko.iam.conformance.Environment;
import dev.cloudeko.iam.conformance.Value;

/**
 * Checks the plaintext of the last decryption.
 */
public record ExpectPlaintext(String plaintext) implements Condition {

  @Override
  public void evaluate(Environment environment) {
    assertThat(environment.get(Value.PLAINTEXT).toStringUtf8()).isEqualTo(plaintext);
  }
}

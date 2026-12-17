package dev.cloudeko.iam.conformance.condition;

import static org.assertj.core.api.Assertions.assertThat;

import dev.cloudeko.iam.conformance.Condition;
import dev.cloudeko.iam.conformance.Environment;
import dev.cloudeko.iam.conformance.Value;
import dev.cloudeko.iam.crypto.v1.VerifyResponse;

/**
 * Checks that the last verification verified, with a version when the version is not empty.
 */
public record ExpectSignatureVerification(String version) implements Condition {

  @Override
  public void evaluate(Environment environment) {
    VerifyResponse verdict = environment.get(Value.VERIFICATION);
    assertThat(verdict.hasVerified()).as("verified: " + verdict).isTrue();
    if (!version.isEmpty()) {
      assertThat(verdict.getVerified().getKeyVersion()).isEqualTo(version);
    }
  }
}

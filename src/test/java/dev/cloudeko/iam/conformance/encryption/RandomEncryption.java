package dev.cloudeko.iam.conformance.encryption;

import dev.cloudeko.iam.conformance.KeyModule;
import dev.cloudeko.iam.conformance.Requirement;
import dev.cloudeko.iam.conformance.Summary;
import dev.cloudeko.iam.conformance.condition.ExpectRandomEncryption;

@Summary("Every encryption of the same plaintext is different.")
final class RandomEncryption extends KeyModule {

  @Override
  protected void run() {
    preparePayments();
    callAndStopOnFailure(new ExpectRandomEncryption("keys/payments", 50), Requirement.KEY_ENCRYPTION);
  }
}

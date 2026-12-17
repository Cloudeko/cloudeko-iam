package dev.cloudeko.iam.conformance.encryption;

import static dev.cloudeko.iam.IamFixture.ANNE;

import dev.cloudeko.iam.conformance.KeyModule;
import dev.cloudeko.iam.conformance.Requirement;
import dev.cloudeko.iam.conformance.Summary;
import dev.cloudeko.iam.conformance.condition.Encrypt;
import dev.cloudeko.iam.conformance.condition.ExpectExtensionRefusal;

@Summary("A ciphertext with bytes added is refused.")
final class CiphertextExtension extends KeyModule {

  @Override
  protected void run() {
    preparePayments();
    call(new Encrypt(ANNE, "keys/payments", "card", "orders/1042"));
    callAndStopOnFailure(new ExpectExtensionRefusal("keys/payments", "orders/1042"), Requirement.KEY_TAMPERING);
  }
}

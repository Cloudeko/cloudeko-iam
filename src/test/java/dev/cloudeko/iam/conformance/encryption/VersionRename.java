package dev.cloudeko.iam.conformance.encryption;

import static dev.cloudeko.iam.IamFixture.ANNE;

import dev.cloudeko.iam.conformance.KeyModule;
import dev.cloudeko.iam.conformance.Requirement;
import dev.cloudeko.iam.conformance.Summary;
import dev.cloudeko.iam.conformance.condition.Encrypt;
import dev.cloudeko.iam.conformance.condition.ExpectVersionRenameRefusal;
import dev.cloudeko.iam.conformance.condition.RotateKey;

@Summary("A ciphertext that names another version of its key is refused.")
final class VersionRename extends KeyModule {

  @Override
  protected void run() {
    preparePayments();
    call(new Encrypt(ANNE, "keys/payments", "card", "orders/1042"));
    call(new RotateKey(ANNE, "keys/payments"));
    callAndStopOnFailure(new ExpectVersionRenameRefusal("keys/payments", "orders/1042", "payments-1", "payments-2"),
        Requirement.KEY_TAMPERING);
  }
}

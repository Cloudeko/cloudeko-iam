package dev.cloudeko.iam.conformance.encryption;

import static dev.cloudeko.iam.IamFixture.ANNE;

import dev.cloudeko.iam.conformance.KeyModule;
import dev.cloudeko.iam.conformance.Requirement;
import dev.cloudeko.iam.conformance.Summary;
import dev.cloudeko.iam.conformance.Value;
import dev.cloudeko.iam.conformance.condition.Decrypt;
import dev.cloudeko.iam.conformance.condition.Encrypt;
import dev.cloudeko.iam.conformance.condition.ExpectEncryptionVersion;
import dev.cloudeko.iam.conformance.condition.ExpectPlaintext;
import dev.cloudeko.iam.conformance.condition.ExpectPlaintextSecrecy;

@Summary("A key decrypts what it encrypted, and names the version.")
final class EncryptionRoundTrip extends KeyModule {

  @Override
  protected void run() {
    preparePayments();
    callAndStopOnFailure(new Encrypt(ANNE, "keys/payments", "4111 1111 1111 1111", "orders/1042"), Requirement.KEY_ENCRYPTION);
    callAndContinueOnFailure(new ExpectEncryptionVersion("keyVersions/payments-1"), Requirement.KEY_ENCRYPTION);
    callAndContinueOnFailure(new ExpectPlaintextSecrecy("4111"), Requirement.KEY_ENCRYPTION);
    callAndStopOnFailure(new Decrypt(ANNE, "keys/payments", Value.CIPHERTEXT, "orders/1042"), Requirement.KEY_ENCRYPTION);
    callAndStopOnFailure(new ExpectPlaintext("4111 1111 1111 1111"), Requirement.KEY_ENCRYPTION);
  }
}

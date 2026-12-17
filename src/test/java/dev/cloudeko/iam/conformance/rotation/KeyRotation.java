package dev.cloudeko.iam.conformance.rotation;

import static dev.cloudeko.iam.IamFixture.ANNE;

import dev.cloudeko.iam.conformance.KeyModule;
import dev.cloudeko.iam.conformance.Requirement;
import dev.cloudeko.iam.conformance.Summary;
import dev.cloudeko.iam.conformance.Value;
import dev.cloudeko.iam.conformance.condition.Decrypt;
import dev.cloudeko.iam.conformance.condition.Encrypt;
import dev.cloudeko.iam.conformance.condition.ExpectEncryptionVersion;
import dev.cloudeko.iam.conformance.condition.ExpectKeyVersions;
import dev.cloudeko.iam.conformance.condition.ExpectPlaintext;
import dev.cloudeko.iam.conformance.condition.ExpectPrimaryVersion;
import dev.cloudeko.iam.conformance.condition.GetKey;
import dev.cloudeko.iam.conformance.condition.KeepCiphertext;
import dev.cloudeko.iam.conformance.condition.ListKeyVersions;
import dev.cloudeko.iam.conformance.condition.RotateKey;
import java.util.List;

@Summary("A rotation makes the next version primary and keeps the old one readable.")
final class KeyRotation extends KeyModule {

  @Override
  protected void run() {
    preparePayments();
    call(new Encrypt(ANNE, "keys/payments", "card", ""));
    call(new KeepCiphertext(Value.OLD_CIPHERTEXT));
    callAndStopOnFailure(new RotateKey(ANNE, "keys/payments"), Requirement.KEY_ROTATION);
    callAndContinueOnFailure(new ExpectPrimaryVersion("keyVersions/payments-2"), Requirement.KEY_ROTATION);
    call(new GetKey(ANNE, "keys/payments", Value.KEY));
    callAndContinueOnFailure(new ExpectPrimaryVersion("keyVersions/payments-2"), Requirement.KEY_ROTATION);
    call(new Encrypt(ANNE, "keys/payments", "card", ""));
    callAndContinueOnFailure(new ExpectEncryptionVersion("keyVersions/payments-2"), Requirement.KEY_ROTATION);
    callAndContinueOnFailure(new Decrypt(ANNE, "keys/payments", Value.OLD_CIPHERTEXT, ""), Requirement.KEY_ROTATION);
    callAndContinueOnFailure(new ExpectPlaintext("card"), Requirement.KEY_ROTATION);
    call(new ListKeyVersions(ANNE, "keys/payments"));
    callAndContinueOnFailure(new ExpectKeyVersions(List.of("keyVersions/payments-1", "keyVersions/payments-2")),
        Requirement.KEY_ROTATION);
  }
}

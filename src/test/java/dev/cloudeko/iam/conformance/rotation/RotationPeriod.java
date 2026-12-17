package dev.cloudeko.iam.conformance.rotation;

import static dev.cloudeko.iam.IamFixture.ANNE;

import dev.cloudeko.iam.conformance.KeyModule;
import dev.cloudeko.iam.conformance.Requirement;
import dev.cloudeko.iam.conformance.Summary;
import dev.cloudeko.iam.conformance.condition.CreateKey;
import dev.cloudeko.iam.conformance.condition.Encrypt;
import dev.cloudeko.iam.conformance.condition.ExpectEncryptionVersion;
import dev.cloudeko.iam.conformance.condition.MakeResourceOlder;
import dev.cloudeko.iam.crypto.v1.Algorithm;
import java.time.Duration;

@Summary("A key rotates at its first use after its period, once.")
final class RotationPeriod extends KeyModule {

  @Override
  protected void run() {
    prepareOrganization();
    call(new CreateKey("acme.dev/Organization:organizations/acme", "payments", Algorithm.AES256_GCM, Duration.ofHours(1)));
    call(new MakeResourceOlder("keys/payments", Duration.ofMinutes(59)));
    call(new Encrypt(ANNE, "keys/payments", "card", ""));
    callAndStopOnFailure(new ExpectEncryptionVersion("keyVersions/payments-1"), Requirement.KEY_SCHEDULE);
    call(new MakeResourceOlder("keys/payments", Duration.ofMinutes(2)));
    call(new Encrypt(ANNE, "keys/payments", "card", ""));
    callAndStopOnFailure(new ExpectEncryptionVersion("keyVersions/payments-2"), Requirement.KEY_SCHEDULE);
    call(new Encrypt(ANNE, "keys/payments", "card", ""));
    callAndStopOnFailure(new ExpectEncryptionVersion("keyVersions/payments-2"), Requirement.KEY_SCHEDULE);
  }
}

package dev.cloudeko.iam.conformance.rotation;

import static dev.cloudeko.iam.IamFixture.ANNE;

import dev.cloudeko.iam.conformance.KeyModule;
import dev.cloudeko.iam.conformance.Requirement;
import dev.cloudeko.iam.conformance.Summary;
import dev.cloudeko.iam.conformance.condition.Encrypt;
import dev.cloudeko.iam.conformance.condition.ExpectEncryptionVersion;
import dev.cloudeko.iam.conformance.condition.MakeResourceOlder;
import java.time.Duration;

@Summary("A key without a period never rotates on its own.")
final class NoRotationPeriod extends KeyModule {

  @Override
  protected void run() {
    preparePayments();
    call(new MakeResourceOlder("keys/payments", Duration.ofDays(3650)));
    call(new Encrypt(ANNE, "keys/payments", "card", ""));
    callAndStopOnFailure(new ExpectEncryptionVersion("keyVersions/payments-1"), Requirement.KEY_SCHEDULE);
  }
}

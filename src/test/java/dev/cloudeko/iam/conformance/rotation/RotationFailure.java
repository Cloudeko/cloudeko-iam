package dev.cloudeko.iam.conformance.rotation;

import static dev.cloudeko.iam.IamFixture.ANNE;

import dev.cloudeko.iam.conformance.KeyModule;
import dev.cloudeko.iam.conformance.Requirement;
import dev.cloudeko.iam.conformance.Summary;
import dev.cloudeko.iam.conformance.condition.CreateKey;
import dev.cloudeko.iam.conformance.condition.Encrypt;
import dev.cloudeko.iam.conformance.condition.ExpectEncryptionVersion;
import dev.cloudeko.iam.conformance.condition.ExpectStatus;
import dev.cloudeko.iam.conformance.condition.MakeResourceOlder;
import dev.cloudeko.iam.conformance.condition.RenameTable;
import dev.cloudeko.iam.crypto.v1.Algorithm;
import io.vertx.grpc.common.GrpcStatus;
import java.time.Duration;

@Summary("A scheduled rotation that fails is due again at the next use, not a period later.")
final class RotationFailure extends KeyModule {

  @Override
  protected void run() {
    prepareOrganization();
    call(new CreateKey("acme.dev/Organization:organizations/acme", "payments", Algorithm.AES256_GCM, Duration.ofHours(1)));
    call(new MakeResourceOlder("keys/payments", Duration.ofMinutes(61)));
    call(new RenameTable("iam_key_version", "iam_key_version_away"));
    try {
      callAndStopOnFailure(new ExpectStatus(GrpcStatus.INTERNAL, new Encrypt(ANNE, "keys/payments", "card", "")),
          Requirement.KEY_ROTATION_RETRY);
    } finally {
      call(new RenameTable("iam_key_version_away", "iam_key_version"));
    }
    call(new Encrypt(ANNE, "keys/payments", "card", ""));
    callAndStopOnFailure(new ExpectEncryptionVersion("keyVersions/payments-2"), Requirement.KEY_ROTATION_RETRY);
  }
}

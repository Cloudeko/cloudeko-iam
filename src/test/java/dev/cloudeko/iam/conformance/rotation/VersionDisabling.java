package dev.cloudeko.iam.conformance.rotation;

import static dev.cloudeko.iam.IamFixture.ANNE;

import dev.cloudeko.iam.conformance.KeyModule;
import dev.cloudeko.iam.conformance.Requirement;
import dev.cloudeko.iam.conformance.Summary;
import dev.cloudeko.iam.conformance.Value;
import dev.cloudeko.iam.conformance.condition.Decrypt;
import dev.cloudeko.iam.conformance.condition.Encrypt;
import dev.cloudeko.iam.conformance.condition.ExpectPlaintext;
import dev.cloudeko.iam.conformance.condition.ExpectStatus;
import dev.cloudeko.iam.conformance.condition.KeepCiphertext;
import dev.cloudeko.iam.conformance.condition.RotateKey;
import dev.cloudeko.iam.conformance.condition.SetVersionState;
import dev.cloudeko.iam.crypto.v1.KeyVersion;
import io.vertx.grpc.common.GrpcStatus;

@Summary("A disabled version no longer decrypts until it is enabled again.")
final class VersionDisabling extends KeyModule {

  @Override
  protected void run() {
    preparePayments();
    call(new Encrypt(ANNE, "keys/payments", "card", ""));
    call(new KeepCiphertext(Value.OLD_CIPHERTEXT));
    call(new RotateKey(ANNE, "keys/payments"));
    call(new SetVersionState("keyVersions/payments-1", 1, KeyVersion.State.DISABLED));
    callAndStopOnFailure(
        new ExpectStatus(GrpcStatus.FAILED_PRECONDITION, new Decrypt(ANNE, "keys/payments", Value.OLD_CIPHERTEXT, "")),
        Requirement.KEY_VERSION_STATE);
    call(new SetVersionState("keyVersions/payments-1", 2, KeyVersion.State.ENABLED));
    callAndStopOnFailure(new Decrypt(ANNE, "keys/payments", Value.OLD_CIPHERTEXT, ""), Requirement.KEY_VERSION_STATE);
    callAndStopOnFailure(new ExpectPlaintext("card"), Requirement.KEY_VERSION_STATE);
  }
}

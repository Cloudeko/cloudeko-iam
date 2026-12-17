package dev.cloudeko.iam.conformance.rotation;

import static dev.cloudeko.iam.IamFixture.ANNE;

import dev.cloudeko.iam.conformance.KeyModule;
import dev.cloudeko.iam.conformance.Requirement;
import dev.cloudeko.iam.conformance.Summary;
import dev.cloudeko.iam.conformance.condition.ExpectStatus;
import dev.cloudeko.iam.conformance.condition.RotateKey;
import dev.cloudeko.iam.conformance.condition.SetVersionState;
import dev.cloudeko.iam.crypto.v1.KeyVersion;
import io.vertx.grpc.common.GrpcStatus;

@Summary("A version is ENABLED or DISABLED.")
final class VersionStateValue extends KeyModule {

  @Override
  protected void run() {
    preparePayments();
    call(new RotateKey(ANNE, "keys/payments"));
    callAndStopOnFailure(new ExpectStatus(GrpcStatus.INVALID_ARGUMENT, new SetVersionState("keyVersions/payments-1", 1,
        KeyVersion.State.STATE_UNSPECIFIED)), Requirement.KEY_VERSION_STATE);
  }
}

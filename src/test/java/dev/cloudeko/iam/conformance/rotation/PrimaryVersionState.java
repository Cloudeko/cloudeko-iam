package dev.cloudeko.iam.conformance.rotation;

import dev.cloudeko.iam.conformance.KeyModule;
import dev.cloudeko.iam.conformance.Requirement;
import dev.cloudeko.iam.conformance.Summary;
import dev.cloudeko.iam.conformance.condition.DeleteKeyVersion;
import dev.cloudeko.iam.conformance.condition.ExpectStatus;
import dev.cloudeko.iam.conformance.condition.SetVersionState;
import dev.cloudeko.iam.crypto.v1.KeyVersion;
import io.vertx.grpc.common.GrpcStatus;

@Summary("The primary version is neither disabled nor destroyed.")
final class PrimaryVersionState extends KeyModule {

  @Override
  protected void run() {
    preparePayments();
    callAndContinueOnFailure(new ExpectStatus(GrpcStatus.FAILED_PRECONDITION, new SetVersionState("keyVersions/payments-1", 1,
        KeyVersion.State.DISABLED)), Requirement.KEY_VERSION_STATE);
    callAndContinueOnFailure(new ExpectStatus(GrpcStatus.FAILED_PRECONDITION, new DeleteKeyVersion("keyVersions/payments-1")),
        Requirement.KEY_VERSION_STATE);
  }
}

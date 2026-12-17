package dev.cloudeko.iam.conformance.signing;

import static dev.cloudeko.iam.IamFixture.ANNE;

import dev.cloudeko.iam.conformance.KeyModule;
import dev.cloudeko.iam.conformance.Requirement;
import dev.cloudeko.iam.conformance.Summary;
import dev.cloudeko.iam.conformance.condition.ExpectStatus;
import dev.cloudeko.iam.conformance.condition.SignEmpty;
import dev.cloudeko.iam.conformance.condition.VerifyEmpty;
import io.vertx.grpc.common.GrpcStatus;

@Summary("A request names what to sign and what to verify.")
final class EmptySigningRequest extends KeyModule {

  @Override
  protected void run() {
    prepareOauth();
    callAndContinueOnFailure(new ExpectStatus(GrpcStatus.INVALID_ARGUMENT, new SignEmpty(ANNE, "keys/oauth")),
        Requirement.KEY_REQUEST);
    callAndContinueOnFailure(new ExpectStatus(GrpcStatus.INVALID_ARGUMENT, new VerifyEmpty(ANNE, "keys/oauth")),
        Requirement.KEY_REQUEST);
  }
}

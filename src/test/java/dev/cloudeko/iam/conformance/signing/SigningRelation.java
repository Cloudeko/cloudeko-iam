package dev.cloudeko.iam.conformance.signing;

import static dev.cloudeko.iam.IamFixture.ANNE;
import static dev.cloudeko.iam.IamFixture.BOB;

import dev.cloudeko.iam.conformance.KeyModule;
import dev.cloudeko.iam.conformance.Requirement;
import dev.cloudeko.iam.conformance.Summary;
import dev.cloudeko.iam.conformance.condition.ExpectSignatureVerification;
import dev.cloudeko.iam.conformance.condition.ExpectStatus;
import dev.cloudeko.iam.conformance.condition.GrantRelation;
import dev.cloudeko.iam.conformance.condition.SignToken;
import dev.cloudeko.iam.conformance.condition.VerifyToken;
import io.vertx.grpc.common.GrpcStatus;

@Summary("Signing and verifying need their relations.")
final class SigningRelation extends KeyModule {

  @Override
  protected void run() {
    prepareOauth();
    call(new SignToken(ANNE, "keys/oauth", 600, "at+jwt"));
    callAndContinueOnFailure(new ExpectStatus(GrpcStatus.PERMISSION_DENIED, new VerifyToken(BOB, "keys/oauth")),
        Requirement.KEY_PERMISSION);
    call(new GrantRelation(ANNE, "iam.cloudeko.dev/Key:keys/oauth", "verifier", "iam.cloudeko.dev/Account:*"));
    callAndContinueOnFailure(new VerifyToken(BOB, "keys/oauth"), Requirement.KEY_PERMISSION);
    callAndContinueOnFailure(new ExpectSignatureVerification(""), Requirement.KEY_PERMISSION);
    callAndContinueOnFailure(new ExpectStatus(GrpcStatus.PERMISSION_DENIED, new SignToken(BOB, "keys/oauth", 600, "at+jwt")),
        Requirement.KEY_PERMISSION);
  }
}

package dev.cloudeko.iam.conformance.signing;

import static dev.cloudeko.iam.IamFixture.ANNE;

import dev.cloudeko.iam.conformance.KeyModule;
import dev.cloudeko.iam.conformance.Requirement;
import dev.cloudeko.iam.conformance.Summary;
import dev.cloudeko.iam.conformance.condition.ExpectRejection;
import dev.cloudeko.iam.conformance.condition.ForgeAlgorithmConfusion;
import dev.cloudeko.iam.conformance.condition.VerifyToken;
import dev.cloudeko.iam.crypto.v1.Rejected;

@Summary("A token signed with HS256 over the published public key is rejected.")
final class AlgorithmConfusion extends KeyModule {

  @Override
  protected void run() {
    prepareOauth();
    call(new ForgeAlgorithmConfusion("keys/oauth", "keyVersions/oauth-1"));
    call(new VerifyToken(ANNE, "keys/oauth"));
    callAndStopOnFailure(new ExpectRejection(Rejected.Reason.ALGORITHM), Requirement.JWT_FORGERY);
  }
}

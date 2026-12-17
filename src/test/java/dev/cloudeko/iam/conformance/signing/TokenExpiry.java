package dev.cloudeko.iam.conformance.signing;

import static dev.cloudeko.iam.IamFixture.ANNE;

import dev.cloudeko.iam.conformance.KeyModule;
import dev.cloudeko.iam.conformance.Requirement;
import dev.cloudeko.iam.conformance.Summary;
import dev.cloudeko.iam.conformance.condition.ExpectRejection;
import dev.cloudeko.iam.conformance.condition.SignToken;
import dev.cloudeko.iam.conformance.condition.VerifyToken;
import dev.cloudeko.iam.crypto.v1.Rejected;
import java.util.Map;

@Summary("A token that expired, or that has no expiry, is rejected.")
final class TokenExpiry extends KeyModule {

  @Override
  protected void run() {
    prepareOauth();
    call(new SignToken(ANNE, "keys/oauth", -60, "at+jwt"));
    call(new VerifyToken(ANNE, "keys/oauth"));
    callAndContinueOnFailure(new ExpectRejection(Rejected.Reason.EXPIRED), Requirement.JWT_TIME);
    call(new SignToken(ANNE, "keys/oauth", 600, "at+jwt", Map.of("exp", SignToken.ABSENT)));
    call(new VerifyToken(ANNE, "keys/oauth"));
    callAndContinueOnFailure(new ExpectRejection(Rejected.Reason.EXPIRED), Requirement.JWT_TIME);
    call(new SignToken(ANNE, "keys/oauth", 600, "at+jwt", Map.of("exp", "tomorrow")));
    call(new VerifyToken(ANNE, "keys/oauth"));
    callAndContinueOnFailure(new ExpectRejection(Rejected.Reason.EXPIRED), Requirement.JWT_TIME);
  }
}

package dev.cloudeko.iam.conformance.signing;

import static dev.cloudeko.iam.IamFixture.ANNE;

import dev.cloudeko.iam.conformance.KeyModule;
import dev.cloudeko.iam.conformance.Requirement;
import dev.cloudeko.iam.conformance.Summary;
import dev.cloudeko.iam.conformance.condition.ExpectRejection;
import dev.cloudeko.iam.conformance.condition.ExpectSignatureVerification;
import dev.cloudeko.iam.conformance.condition.SignToken;
import dev.cloudeko.iam.conformance.condition.VerifyToken;
import dev.cloudeko.iam.crypto.v1.Rejected;

@Summary("The leeway covers clock skew, and no more; without one, the clock skew of the options does.")
final class TokenLeeway extends KeyModule {

  @Override
  protected void run() {
    prepareOauth();
    call(new SignToken(ANNE, "keys/oauth", -20, "at+jwt"));
    call(new VerifyToken(ANNE, "keys/oauth"));
    callAndContinueOnFailure(new ExpectSignatureVerification(""), Requirement.JWT_TIME);
    call(new VerifyToken(ANNE, "keys/oauth", SignToken.ISSUER, SignToken.AUDIENCE, -1));
    callAndContinueOnFailure(new ExpectRejection(Rejected.Reason.EXPIRED), Requirement.JWT_TIME);
    call(new SignToken(ANNE, "keys/oauth", -2, "at+jwt"));
    call(new VerifyToken(ANNE, "keys/oauth", SignToken.ISSUER, SignToken.AUDIENCE, -1));
    callAndContinueOnFailure(new ExpectSignatureVerification(""), Requirement.JWT_TIME);
    call(new SignToken(ANNE, "keys/oauth", -31, "at+jwt"));
    call(new VerifyToken(ANNE, "keys/oauth"));
    callAndContinueOnFailure(new ExpectRejection(Rejected.Reason.EXPIRED), Requirement.JWT_TIME);
  }
}

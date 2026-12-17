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
import java.util.List;
import java.util.Map;

@Summary("A token for another audience is rejected, and an audience list must hold the expected one.")
final class TokenAudience extends KeyModule {

  @Override
  protected void run() {
    prepareOauth();
    call(new SignToken(ANNE, "keys/oauth", 600, "at+jwt"));
    call(new VerifyToken(ANNE, "keys/oauth", SignToken.ISSUER, "https://other.example", 30));
    callAndContinueOnFailure(new ExpectRejection(Rejected.Reason.AUDIENCE), Requirement.JWT_CLAIMS);
    call(new SignToken(ANNE, "keys/oauth", 600, "at+jwt", Map.of("aud", List.of(SignToken.AUDIENCE,
        "https://admin.acme.dev"))));
    call(new VerifyToken(ANNE, "keys/oauth"));
    callAndContinueOnFailure(new ExpectSignatureVerification(""), Requirement.JWT_CLAIMS);
    call(new SignToken(ANNE, "keys/oauth", 600, "at+jwt", Map.of("aud", List.of("https://admin.acme.dev"))));
    call(new VerifyToken(ANNE, "keys/oauth"));
    callAndContinueOnFailure(new ExpectRejection(Rejected.Reason.AUDIENCE), Requirement.JWT_CLAIMS);
    call(new SignToken(ANNE, "keys/oauth", 600, "at+jwt", Map.of("aud", SignToken.ABSENT)));
    call(new VerifyToken(ANNE, "keys/oauth"));
    callAndContinueOnFailure(new ExpectRejection(Rejected.Reason.AUDIENCE), Requirement.JWT_CLAIMS);
  }
}

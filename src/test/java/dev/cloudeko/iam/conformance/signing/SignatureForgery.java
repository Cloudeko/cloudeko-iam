package dev.cloudeko.iam.conformance.signing;

import static dev.cloudeko.iam.IamFixture.ANNE;

import dev.cloudeko.iam.conformance.KeyModule;
import dev.cloudeko.iam.conformance.Requirement;
import dev.cloudeko.iam.conformance.Summary;
import dev.cloudeko.iam.conformance.condition.ExpectRejection;
import dev.cloudeko.iam.conformance.condition.ForgeToken;
import dev.cloudeko.iam.conformance.condition.SignToken;
import dev.cloudeko.iam.conformance.condition.TokenForgery;
import dev.cloudeko.iam.conformance.condition.VerifyToken;
import dev.cloudeko.iam.crypto.v1.Rejected;
import java.util.List;
import java.util.Set;

@Summary("A token with a changed or missing signature is rejected.")
final class SignatureForgery extends KeyModule {

  @Override
  protected void run() {
    prepareOauth();
    for (TokenForgery forgery : List.of(TokenForgery.REVERSED_SIGNATURE, TokenForgery.EMPTY_SIGNATURE)) {
      call(new SignToken(ANNE, "keys/oauth", 600, "at+jwt"));
      call(new ForgeToken(forgery));
      call(new VerifyToken(ANNE, "keys/oauth"));
      callAndContinueOnFailure(new ExpectRejection(Set.of(Rejected.Reason.SIGNATURE, Rejected.Reason.MALFORMED)),
          Requirement.JWT_FORGERY);
    }
    call(new SignToken(ANNE, "keys/oauth", 600, "at+jwt"));
    call(new ForgeToken(TokenForgery.NO_SIGNATURE));
    call(new VerifyToken(ANNE, "keys/oauth"));
    callAndContinueOnFailure(new ExpectRejection(Rejected.Reason.MALFORMED), Requirement.JWT_FORGERY);
  }
}

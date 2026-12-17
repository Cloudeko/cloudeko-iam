package dev.cloudeko.iam.conformance.signing;

import static dev.cloudeko.iam.IamFixture.ANNE;

import dev.cloudeko.iam.conformance.KeyModule;
import dev.cloudeko.iam.conformance.Requirement;
import dev.cloudeko.iam.conformance.Summary;
import dev.cloudeko.iam.conformance.condition.CreateKey;
import dev.cloudeko.iam.conformance.condition.ExpectRejection;
import dev.cloudeko.iam.conformance.condition.ForgeToken;
import dev.cloudeko.iam.conformance.condition.SignToken;
import dev.cloudeko.iam.conformance.condition.TokenForgery;
import dev.cloudeko.iam.conformance.condition.VerifyToken;
import dev.cloudeko.iam.crypto.v1.Algorithm;
import dev.cloudeko.iam.crypto.v1.Rejected;
import java.util.List;

@Summary("A token of another key, or with no key id, names no version of this key.")
final class TokenOfOtherKey extends KeyModule {

  @Override
  protected void run() {
    prepareOauth();
    call(new CreateKey("acme.dev/Organization:organizations/acme", "other", Algorithm.ES256));
    call(new SignToken(ANNE, "keys/other", 600, "at+jwt"));
    call(new VerifyToken(ANNE, "keys/oauth"));
    callAndContinueOnFailure(new ExpectRejection(Rejected.Reason.UNKNOWN_VERSION), Requirement.JWT_FORGERY);
    for (TokenForgery forgery : List.of(TokenForgery.NO_KEY_ID, TokenForgery.UNKNOWN_KEY_ID)) {
      call(new SignToken(ANNE, "keys/oauth", 600, "at+jwt"));
      call(new ForgeToken(forgery));
      call(new VerifyToken(ANNE, "keys/oauth"));
      callAndContinueOnFailure(new ExpectRejection(Rejected.Reason.UNKNOWN_VERSION), Requirement.JWT_FORGERY);
    }
  }
}

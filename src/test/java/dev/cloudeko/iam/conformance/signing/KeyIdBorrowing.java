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

@Summary("A token of another key with its key id changed to this key's fails its signature.")
final class KeyIdBorrowing extends KeyModule {

  @Override
  protected void run() {
    prepareOauth();
    call(new CreateKey("acme.dev/Organization:organizations/acme", "other", Algorithm.ES256));
    call(new SignToken(ANNE, "keys/other", 600, "at+jwt"));
    call(new ForgeToken(TokenForgery.OAUTH_KEY_ID));
    call(new VerifyToken(ANNE, "keys/oauth"));
    callAndStopOnFailure(new ExpectRejection(Rejected.Reason.SIGNATURE), Requirement.JWT_FORGERY);
  }
}

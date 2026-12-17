package dev.cloudeko.iam.conformance.signing;

import static dev.cloudeko.iam.IamFixture.ANNE;

import dev.cloudeko.iam.conformance.KeyModule;
import dev.cloudeko.iam.conformance.Requirement;
import dev.cloudeko.iam.conformance.Summary;
import dev.cloudeko.iam.conformance.condition.CreateKey;
import dev.cloudeko.iam.conformance.condition.ExpectNoPublicKey;
import dev.cloudeko.iam.conformance.condition.ExpectSignatureVerification;
import dev.cloudeko.iam.conformance.condition.SignToken;
import dev.cloudeko.iam.conformance.condition.VerifyToken;
import dev.cloudeko.iam.crypto.v1.Algorithm;

@Summary("A MAC key signs a JWT, and publishes no key.")
final class MacKey extends KeyModule {

  @Override
  protected void run() {
    prepareOrganization();
    call(new CreateKey("acme.dev/Organization:organizations/acme", "codes", Algorithm.HMAC_SHA256));
    call(new SignToken(ANNE, "keys/codes", 600, "at+jwt"));
    call(new VerifyToken(ANNE, "keys/codes"));
    callAndContinueOnFailure(new ExpectSignatureVerification(""), Requirement.KEY_JWT);
    callAndContinueOnFailure(new ExpectNoPublicKey("keys/codes", "keyVersions/codes-1"), Requirement.KEY_JWT);
  }
}

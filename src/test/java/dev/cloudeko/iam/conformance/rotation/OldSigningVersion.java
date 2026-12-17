package dev.cloudeko.iam.conformance.rotation;

import static dev.cloudeko.iam.IamFixture.ANNE;

import dev.cloudeko.iam.conformance.KeyModule;
import dev.cloudeko.iam.conformance.Requirement;
import dev.cloudeko.iam.conformance.Summary;
import dev.cloudeko.iam.conformance.Value;
import dev.cloudeko.iam.conformance.condition.CreateKey;
import dev.cloudeko.iam.conformance.condition.ExpectSignatureVerification;
import dev.cloudeko.iam.conformance.condition.RotateKey;
import dev.cloudeko.iam.conformance.condition.SignData;
import dev.cloudeko.iam.conformance.condition.VerifyData;
import dev.cloudeko.iam.crypto.v1.Algorithm;

@Summary("A signing key's old version still verifies what it signed.")
final class OldSigningVersion extends KeyModule {

  @Override
  protected void run() {
    prepareOrganization();
    call(new CreateKey("acme.dev/Organization:organizations/acme", "codes", Algorithm.HMAC_SHA256));
    call(new SignData(ANNE, "keys/codes", "482913", Value.SIGNATURE));
    call(new RotateKey(ANNE, "keys/codes"));
    callAndStopOnFailure(new VerifyData(ANNE, "keys/codes", "482913", Value.SIGNATURE, ""), Requirement.KEY_ROTATION);
    callAndStopOnFailure(new ExpectSignatureVerification("keyVersions/codes-1"), Requirement.KEY_ROTATION);
  }
}

package dev.cloudeko.iam.conformance.signing;

import static dev.cloudeko.iam.IamFixture.ANNE;

import dev.cloudeko.iam.conformance.KeyModule;
import dev.cloudeko.iam.conformance.Requirement;
import dev.cloudeko.iam.conformance.Summary;
import dev.cloudeko.iam.conformance.Value;
import dev.cloudeko.iam.conformance.condition.CreateKey;
import dev.cloudeko.iam.conformance.condition.ExpectRejection;
import dev.cloudeko.iam.conformance.condition.SignData;
import dev.cloudeko.iam.conformance.condition.VerifyData;
import dev.cloudeko.iam.crypto.v1.Algorithm;
import dev.cloudeko.iam.crypto.v1.Rejected;
import java.util.List;

@Summary("A named version that the key does not have is rejected.")
final class UnknownSigningVersion extends KeyModule {

  @Override
  protected void run() {
    prepareOrganization();
    call(new CreateKey("acme.dev/Organization:organizations/acme", "codes", Algorithm.HMAC_SHA256));
    call(new CreateKey("acme.dev/Organization:organizations/acme", "other", Algorithm.HMAC_SHA256));
    call(new SignData(ANNE, "keys/codes", "482913", Value.SIGNATURE));
    for (String version : List.of("keyVersions/other-1", "keyVersions/codes-7")) {
      call(new VerifyData(ANNE, "keys/codes", "482913", Value.SIGNATURE, version));
      callAndContinueOnFailure(new ExpectRejection(Rejected.Reason.UNKNOWN_VERSION), Requirement.KEY_SIGNATURE);
    }
  }
}

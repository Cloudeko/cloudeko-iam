package dev.cloudeko.iam.conformance.signing;

import static dev.cloudeko.iam.IamFixture.ANNE;

import dev.cloudeko.iam.conformance.KeyModule;
import dev.cloudeko.iam.conformance.Requirement;
import dev.cloudeko.iam.conformance.Summary;
import dev.cloudeko.iam.conformance.Value;
import dev.cloudeko.iam.conformance.condition.CreateKey;
import dev.cloudeko.iam.conformance.condition.ExpectRejection;
import dev.cloudeko.iam.conformance.condition.ExpectSignatureVerification;
import dev.cloudeko.iam.conformance.condition.SignData;
import dev.cloudeko.iam.conformance.condition.VerifyData;
import dev.cloudeko.iam.crypto.v1.Algorithm;
import dev.cloudeko.iam.crypto.v1.Rejected;
import java.util.List;

@Summary("A signature verifies only its own data.")
final class DetachedData extends KeyModule {

  @Override
  protected void run() {
    prepareOrganization();
    call(new CreateKey("acme.dev/Organization:organizations/acme", "codes", Algorithm.HMAC_SHA256));
    call(new SignData(ANNE, "keys/codes", "482913", Value.SIGNATURE));
    call(new VerifyData(ANNE, "keys/codes", "482913", Value.SIGNATURE, ""));
    callAndContinueOnFailure(new ExpectSignatureVerification(""), Requirement.KEY_SIGNATURE);
    for (String data : List.of("482914", "")) {
      call(new VerifyData(ANNE, "keys/codes", data, Value.SIGNATURE, ""));
      callAndContinueOnFailure(new ExpectRejection(Rejected.Reason.SIGNATURE), Requirement.KEY_SIGNATURE);
    }
  }
}

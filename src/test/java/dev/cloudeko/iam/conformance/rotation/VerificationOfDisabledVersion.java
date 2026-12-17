package dev.cloudeko.iam.conformance.rotation;

import static dev.cloudeko.iam.IamFixture.ANNE;

import dev.cloudeko.iam.conformance.KeyModule;
import dev.cloudeko.iam.conformance.Requirement;
import dev.cloudeko.iam.conformance.Summary;
import dev.cloudeko.iam.conformance.Value;
import dev.cloudeko.iam.conformance.condition.CreateKey;
import dev.cloudeko.iam.conformance.condition.ExpectRejection;
import dev.cloudeko.iam.conformance.condition.RotateKey;
import dev.cloudeko.iam.conformance.condition.SetVersionState;
import dev.cloudeko.iam.conformance.condition.SignData;
import dev.cloudeko.iam.conformance.condition.VerifyData;
import dev.cloudeko.iam.crypto.v1.Algorithm;
import dev.cloudeko.iam.crypto.v1.KeyVersion;
import dev.cloudeko.iam.crypto.v1.Rejected;
import java.util.Set;

@Summary("A disabled version is rejected when it verifies.")
final class VerificationOfDisabledVersion extends KeyModule {

  @Override
  protected void run() {
    prepareOrganization();
    call(new CreateKey("acme.dev/Organization:organizations/acme", "codes", Algorithm.HMAC_SHA256));
    call(new SignData(ANNE, "keys/codes", "482913", Value.SIGNATURE));
    call(new RotateKey(ANNE, "keys/codes"));
    call(new SetVersionState("keyVersions/codes-1", 1, KeyVersion.State.DISABLED));
    call(new VerifyData(ANNE, "keys/codes", "482913", Value.SIGNATURE, "keyVersions/codes-1"));
    callAndContinueOnFailure(new ExpectRejection(Rejected.Reason.DISABLED_VERSION), Requirement.KEY_VERSION_STATE);
    call(new VerifyData(ANNE, "keys/codes", "482913", Value.SIGNATURE, ""));
    callAndContinueOnFailure(new ExpectRejection(Set.of(Rejected.Reason.values())), Requirement.KEY_VERSION_STATE);
  }
}

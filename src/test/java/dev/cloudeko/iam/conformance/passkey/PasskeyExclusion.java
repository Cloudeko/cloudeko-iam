package dev.cloudeko.iam.conformance.passkey;

import static dev.cloudeko.iam.IamFixture.ANNE;

import dev.cloudeko.iam.conformance.Requirement;
import dev.cloudeko.iam.conformance.Summary;
import dev.cloudeko.iam.conformance.condition.ExpectPasskeyCreation;
import dev.cloudeko.iam.conformance.condition.StartExchange;

@Summary("An enrolment excludes the passkeys that the account has.")
final class PasskeyExclusion extends PasskeyModule {

  @Override
  protected void run() {
    prepareAnne();
    enrolPasskey();
    call(new StartExchange(ANNE, "enrol-passkey", ""));
    callAndStopOnFailure(new ExpectPasskeyCreation("acme.dev", 1), Requirement.PASSKEY_EXCLUSION);
  }
}

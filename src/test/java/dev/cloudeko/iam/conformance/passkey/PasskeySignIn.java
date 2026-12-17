package dev.cloudeko.iam.conformance.passkey;

import dev.cloudeko.iam.conformance.Requirement;
import dev.cloudeko.iam.conformance.Summary;
import dev.cloudeko.iam.conformance.condition.AnswerPasskeyRequest;
import dev.cloudeko.iam.conformance.condition.ExpectChallenge;
import dev.cloudeko.iam.conformance.condition.ExpectSessionIssue;
import dev.cloudeko.iam.conformance.condition.StartExchange;

@Summary("A passkey of the account signs in.")
final class PasskeySignIn extends PasskeyModule {

  @Override
  protected void run() {
    prepareAnne();
    enrolPasskey();
    call(new StartExchange("", "sign-in", EMAIL));
    callAndStopOnFailure(new ExpectChallenge("cloudeko.iam.authentication.v1.PasskeyAnswer", true),
        Requirement.PASSKEY_SIGN_IN);
    callAndStopOnFailure(new AnswerPasskeyRequest(), Requirement.PASSKEY_SIGN_IN);
    callAndStopOnFailure(new ExpectSessionIssue(), Requirement.PASSKEY_SIGN_IN);
  }
}

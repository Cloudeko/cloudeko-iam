package dev.cloudeko.iam.conformance.passkey;

import static dev.cloudeko.iam.IamFixture.ANNE;

import dev.cloudeko.iam.authentication.v1.Factor;
import dev.cloudeko.iam.conformance.Requirement;
import dev.cloudeko.iam.conformance.Summary;
import dev.cloudeko.iam.conformance.condition.AnswerPasskeyCreation;
import dev.cloudeko.iam.conformance.condition.CreatePasskeyClient;
import dev.cloudeko.iam.conformance.condition.ExpectFactorResult;
import dev.cloudeko.iam.conformance.condition.ExpectPasskeyCreation;
import dev.cloudeko.iam.conformance.condition.StartExchange;

@Summary("A passkey enrols with the creation options that the exchange gives.")
final class PasskeyRegistration extends PasskeyModule {

  @Override
  protected void run() {
    prepareAnne();
    call(new CreatePasskeyClient(ORIGIN));
    call(new StartExchange(ANNE, "enrol-passkey", ""));
    callAndContinueOnFailure(new ExpectPasskeyCreation("acme.dev", 0), Requirement.PASSKEY_ENROLMENT);
    callAndStopOnFailure(new AnswerPasskeyCreation(), Requirement.PASSKEY_ENROLMENT);
    callAndStopOnFailure(new ExpectFactorResult(Factor.Kind.PASSKEY, "accounts/anne"), Requirement.PASSKEY_ENROLMENT);
  }
}

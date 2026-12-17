package dev.cloudeko.iam.conformance.code;

import static dev.cloudeko.iam.IamFixture.ANNE;

import dev.cloudeko.iam.conformance.AccountModule;
import dev.cloudeko.iam.conformance.Requirement;
import dev.cloudeko.iam.conformance.Summary;
import dev.cloudeko.iam.conformance.condition.AnswerCode;
import dev.cloudeko.iam.conformance.condition.ExpectAddressVerification;
import dev.cloudeko.iam.conformance.condition.ExpectDelivery;
import dev.cloudeko.iam.conformance.condition.StartExchange;

@Summary("The code sent to an address verifies it.")
final class CodeVerification extends AccountModule {

  @Override
  protected void run() {
    prepareAnne();
    call(new StartExchange(ANNE, "verify", EMAIL));
    callAndStopOnFailure(new ExpectDelivery(EMAIL, "email"), Requirement.CODE_DELIVERY);
    callAndStopOnFailure(new AnswerCode(), Requirement.CODE_PROOF);
    callAndStopOnFailure(new ExpectAddressVerification(), Requirement.CODE_PROOF);
  }
}

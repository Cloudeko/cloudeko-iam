package dev.cloudeko.iam.conformance.exchange;

import static dev.cloudeko.iam.IamFixture.ANNE;

import dev.cloudeko.iam.authentication.v1.Factor;
import dev.cloudeko.iam.conformance.AccountModule;
import dev.cloudeko.iam.conformance.Requirement;
import dev.cloudeko.iam.conformance.Summary;
import dev.cloudeko.iam.conformance.condition.AnswerPassword;
import dev.cloudeko.iam.conformance.condition.ExpectFactorResult;
import dev.cloudeko.iam.conformance.condition.ExpectResultAccount;
import dev.cloudeko.iam.conformance.condition.StartExchange;

@Summary("An exchange that enrols a factor names it and its account in its result.")
final class FactorResult extends AccountModule {

  @Override
  protected void run() {
    prepareAnne();
    call(new StartExchange(ANNE, "enrol-password", ""));
    callAndStopOnFailure(new AnswerPassword("another correct horse battery"), Requirement.EXCHANGE_RESULT);
    callAndContinueOnFailure(new ExpectResultAccount("accounts/anne"), Requirement.EXCHANGE_RESULT);
    callAndContinueOnFailure(new ExpectFactorResult(Factor.Kind.PASSWORD, "accounts/anne"), Requirement.EXCHANGE_RESULT);
  }
}

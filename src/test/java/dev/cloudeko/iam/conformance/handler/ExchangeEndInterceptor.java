package dev.cloudeko.iam.conformance.handler;

import dev.cloudeko.iam.conformance.AccountModule;
import dev.cloudeko.iam.conformance.Requirement;
import dev.cloudeko.iam.conformance.Summary;
import dev.cloudeko.iam.conformance.condition.AddRecorder;
import dev.cloudeko.iam.conformance.condition.AnswerPassword;
import dev.cloudeko.iam.conformance.condition.ExpectExchangeEnd;
import dev.cloudeko.iam.conformance.condition.ExpectSessionIssue;
import dev.cloudeko.iam.conformance.condition.Moment;
import dev.cloudeko.iam.conformance.condition.StartExchange;

@Summary("An interceptor of the end runs once, for the exchange and its account, and the declared steps run after it.")
final class ExchangeEndInterceptor extends AccountModule {

  @Override
  protected void run() {
    prepareAnne();
    call(new AddRecorder(Moment.END));
    call(new StartExchange("", "sign-in", EMAIL));
    callAndStopOnFailure(new AnswerPassword(PASSWORD), Requirement.HANDLER_EXCHANGE_END);
    callAndContinueOnFailure(new ExpectExchangeEnd("sign-in", "accounts/anne"), Requirement.HANDLER_EXCHANGE_END);
    callAndContinueOnFailure(new ExpectSessionIssue(), Requirement.HANDLER_EXCHANGE_END);
  }
}

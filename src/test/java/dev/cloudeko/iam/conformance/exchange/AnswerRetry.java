package dev.cloudeko.iam.conformance.exchange;

import dev.cloudeko.iam.conformance.AccountModule;
import dev.cloudeko.iam.conformance.Requirement;
import dev.cloudeko.iam.conformance.Summary;
import dev.cloudeko.iam.conformance.condition.ExpectRetryReplay;
import dev.cloudeko.iam.conformance.condition.StartExchange;

@Summary("A retry with the same request id gives the first response, and signs in once.")
final class AnswerRetry extends AccountModule {

  @Override
  protected void run() {
    prepareAnne();
    call(new StartExchange("", "sign-in", EMAIL));
    callAndStopOnFailure(new ExpectRetryReplay(PASSWORD), Requirement.EXCHANGE_RETRY);
  }
}

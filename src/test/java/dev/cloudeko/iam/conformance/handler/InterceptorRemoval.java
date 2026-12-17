package dev.cloudeko.iam.conformance.handler;

import dev.cloudeko.iam.conformance.AccountModule;
import dev.cloudeko.iam.conformance.Requirement;
import dev.cloudeko.iam.conformance.Summary;
import dev.cloudeko.iam.conformance.condition.AddAndRemoveRecorder;
import dev.cloudeko.iam.conformance.condition.AnswerPassword;
import dev.cloudeko.iam.conformance.condition.ExpectInterceptions;
import dev.cloudeko.iam.conformance.condition.Moment;
import dev.cloudeko.iam.conformance.condition.StartExchange;

@Summary("An interceptor that is removed no longer runs.")
final class InterceptorRemoval extends AccountModule {

  @Override
  protected void run() {
    prepareAnne();
    call(new AddAndRemoveRecorder(Moment.END));
    call(new StartExchange("", "sign-in", EMAIL));
    call(new AnswerPassword(PASSWORD));
    callAndStopOnFailure(new ExpectInterceptions(0, "sign-in"), Requirement.HANDLER_REMOVE);
  }
}

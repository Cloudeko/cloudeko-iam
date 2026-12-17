package dev.cloudeko.iam.conformance.handler;

import dev.cloudeko.iam.conformance.AccountModule;
import dev.cloudeko.iam.conformance.Requirement;
import dev.cloudeko.iam.conformance.Summary;
import dev.cloudeko.iam.conformance.condition.AddRecorder;
import dev.cloudeko.iam.conformance.condition.AnswerPassword;
import dev.cloudeko.iam.conformance.condition.ExpectInterceptions;
import dev.cloudeko.iam.conformance.condition.Moment;
import dev.cloudeko.iam.conformance.condition.StartExchange;

@Summary("An interceptor of stages runs when an answer meets a stage.")
final class StageEndInterceptor extends AccountModule {

  @Override
  protected void run() {
    prepareAnne();
    call(new AddRecorder(Moment.STAGE_END));
    call(new StartExchange("", "sign-in", EMAIL));
    call(new AnswerPassword(PASSWORD));
    callAndStopOnFailure(new ExpectInterceptions(1, "sign-in"), Requirement.HANDLER_STAGE_END);
  }
}

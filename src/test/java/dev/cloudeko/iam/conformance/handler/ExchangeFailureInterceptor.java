package dev.cloudeko.iam.conformance.handler;

import dev.cloudeko.iam.conformance.AccountModule;
import dev.cloudeko.iam.conformance.Requirement;
import dev.cloudeko.iam.conformance.Summary;
import dev.cloudeko.iam.conformance.condition.AddRecorder;
import dev.cloudeko.iam.conformance.condition.AnswerPassword;
import dev.cloudeko.iam.conformance.condition.ExpectInterceptions;
import dev.cloudeko.iam.conformance.condition.ExpectStatus;
import dev.cloudeko.iam.conformance.condition.Moment;
import dev.cloudeko.iam.conformance.condition.StartExchange;
import io.vertx.grpc.common.GrpcStatus;

@Summary("An interceptor of failures hears of a wrong answer, and the answer still fails.")
final class ExchangeFailureInterceptor extends AccountModule {

  @Override
  protected void run() {
    prepareAnne();
    call(new AddRecorder(Moment.FAILURE));
    call(new StartExchange("", "sign-in", EMAIL));
    callAndStopOnFailure(new ExpectStatus(GrpcStatus.PERMISSION_DENIED, new AnswerPassword("a wrong password")),
        Requirement.HANDLER_EXCHANGE_FAILURE);
    callAndStopOnFailure(new ExpectInterceptions(1, "sign-in"), Requirement.HANDLER_EXCHANGE_FAILURE);
  }
}

package dev.cloudeko.iam.conformance.handler;

import dev.cloudeko.iam.conformance.AccountModule;
import dev.cloudeko.iam.conformance.Requirement;
import dev.cloudeko.iam.conformance.Summary;
import dev.cloudeko.iam.conformance.condition.AddRefusal;
import dev.cloudeko.iam.conformance.condition.AnswerPassword;
import dev.cloudeko.iam.conformance.condition.ExpectNoSessionIssue;
import dev.cloudeko.iam.conformance.condition.ExpectStatus;
import dev.cloudeko.iam.conformance.condition.Moment;
import dev.cloudeko.iam.conformance.condition.ObserveSessions;
import dev.cloudeko.iam.conformance.condition.StartExchange;
import io.vertx.grpc.common.GrpcStatus;

@Summary("An interceptor of the end can stop the exchange with its own status, before the exchange issues a session.")
final class ExchangeEndRefusal extends AccountModule {

  @Override
  protected void run() {
    prepareAnne();
    call(new ObserveSessions());
    call(new AddRefusal(Moment.END, GrpcStatus.FAILED_PRECONDITION));
    call(new StartExchange("", "sign-in", EMAIL));
    callAndStopOnFailure(new ExpectStatus(GrpcStatus.FAILED_PRECONDITION, new AnswerPassword(PASSWORD)),
        Requirement.HANDLER_EXCHANGE_END);
    callAndContinueOnFailure(new ExpectNoSessionIssue(), Requirement.HANDLER_EXCHANGE_END);
  }
}

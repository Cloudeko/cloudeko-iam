package dev.cloudeko.iam.conformance.password;

import dev.cloudeko.iam.conformance.AccountModule;
import dev.cloudeko.iam.conformance.Requirement;
import dev.cloudeko.iam.conformance.Summary;
import dev.cloudeko.iam.conformance.condition.AnswerPassword;
import dev.cloudeko.iam.conformance.condition.ExpectSessionIssue;
import dev.cloudeko.iam.conformance.condition.ExpectStatus;
import dev.cloudeko.iam.conformance.condition.StartExchange;
import io.vertx.grpc.common.GrpcStatus;

@Summary("A wrong password keeps the exchange at its revision, so the right one still signs in.")
final class WrongPasswordRetry extends AccountModule {

  @Override
  protected void run() {
    prepareAnne();
    call(new StartExchange("", "sign-in", EMAIL));
    callAndStopOnFailure(new ExpectStatus(GrpcStatus.PERMISSION_DENIED, new AnswerPassword("not the password")),
        Requirement.EXCHANGE_WRONG);
    callAndStopOnFailure(new AnswerPassword(PASSWORD), Requirement.EXCHANGE_WRONG);
    callAndStopOnFailure(new ExpectSessionIssue(), Requirement.EXCHANGE_WRONG);
  }
}

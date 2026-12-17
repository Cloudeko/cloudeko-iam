package dev.cloudeko.iam.conformance.password;

import dev.cloudeko.iam.conformance.AccountModule;
import dev.cloudeko.iam.conformance.Requirement;
import dev.cloudeko.iam.conformance.Summary;
import dev.cloudeko.iam.conformance.condition.AnswerPassword;
import dev.cloudeko.iam.conformance.condition.AnswerWrongPasswordsAtOnce;
import dev.cloudeko.iam.conformance.condition.ExpectStatus;
import dev.cloudeko.iam.conformance.condition.StartExchange;
import io.vertx.grpc.common.GrpcStatus;

@Summary("Wrong answers at once count each, so that guessing in parallel passes no more than the most answers.")
final class WrongAnswersAtOnce extends AccountModule {

  @Override
  protected void run() {
    prepareAnne();
    call(new StartExchange("", "sign-in", EMAIL));
    callAndStopOnFailure(new AnswerWrongPasswordsAtOnce(10), Requirement.EXCHANGE_ANSWERS);
    callAndStopOnFailure(new ExpectStatus(GrpcStatus.RESOURCE_EXHAUSTED, new AnswerPassword(PASSWORD)),
        Requirement.EXCHANGE_ANSWERS);
  }
}

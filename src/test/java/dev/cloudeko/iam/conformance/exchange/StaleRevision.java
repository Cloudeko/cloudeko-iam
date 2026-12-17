package dev.cloudeko.iam.conformance.exchange;

import dev.cloudeko.iam.conformance.AccountModule;
import dev.cloudeko.iam.conformance.Requirement;
import dev.cloudeko.iam.conformance.Summary;
import dev.cloudeko.iam.conformance.condition.AnswerAtRevision;
import dev.cloudeko.iam.conformance.condition.AnswerPassword;
import dev.cloudeko.iam.conformance.condition.ExpectStatus;
import dev.cloudeko.iam.conformance.condition.StartExchange;
import io.vertx.grpc.common.GrpcStatus;

@Summary("An answer names the revision of the exchange, and a stale one is aborted.")
final class StaleRevision extends AccountModule {

  @Override
  protected void run() {
    prepareAnne();
    call(new StartExchange("", "sign-in-with-two-factors", EMAIL));
    call(new AnswerPassword(PASSWORD));
    callAndContinueOnFailure(new ExpectStatus(GrpcStatus.ABORTED, new AnswerAtRevision(0, PASSWORD)),
        Requirement.EXCHANGE_REVISION);
    callAndContinueOnFailure(new ExpectStatus(GrpcStatus.ABORTED, new AnswerAtRevision(5, PASSWORD)),
        Requirement.EXCHANGE_REVISION);
  }
}

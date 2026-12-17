package dev.cloudeko.iam.conformance.exchange;

import dev.cloudeko.iam.conformance.AccountModule;
import dev.cloudeko.iam.conformance.Requirement;
import dev.cloudeko.iam.conformance.Summary;
import dev.cloudeko.iam.conformance.condition.AnswerPassword;
import dev.cloudeko.iam.conformance.condition.ExpectResultAccount;
import dev.cloudeko.iam.conformance.condition.ExpectStatus;
import dev.cloudeko.iam.conformance.condition.StartExchange;
import io.vertx.grpc.common.GrpcStatus;

@Summary("An exchange that takes an identifier needs one; the matches of the declaration find its kind when none is named.")
final class IdentifierKindMatch extends AccountModule {

  @Override
  protected void run() {
    prepareAnne();
    callAndContinueOnFailure(new ExpectStatus(GrpcStatus.INVALID_ARGUMENT, new StartExchange("", "sign-in", "")),
        Requirement.EXCHANGE_IDENTIFIER);
    callAndStopOnFailure(new StartExchange("", "sign-in", "", "Anne@Acme.dev"), Requirement.EXCHANGE_IDENTIFIER);
    call(new AnswerPassword(PASSWORD));
    callAndStopOnFailure(new ExpectResultAccount("accounts/anne"), Requirement.EXCHANGE_IDENTIFIER);
  }
}

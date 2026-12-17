package dev.cloudeko.iam.conformance.exchange;

import dev.cloudeko.iam.conformance.AccountModule;
import dev.cloudeko.iam.conformance.Requirement;
import dev.cloudeko.iam.conformance.Summary;
import dev.cloudeko.iam.conformance.condition.ExpectStatus;
import dev.cloudeko.iam.conformance.condition.StartExchange;
import io.vertx.grpc.common.GrpcStatus;

@Summary("An exchange that takes the account needs a subject that is an account.")
final class AccountSubject extends AccountModule {

  @Override
  protected void run() {
    prepareAnne();
    callAndContinueOnFailure(new ExpectStatus(GrpcStatus.INVALID_ARGUMENT, new StartExchange("", "enrol-password", "")),
        Requirement.EXCHANGE_SUBJECT);
    callAndContinueOnFailure(new ExpectStatus(GrpcStatus.INVALID_ARGUMENT, new StartExchange("acme.dev/Group:groups/finance",
        "enrol-password", "")), Requirement.EXCHANGE_SUBJECT);
    callAndContinueOnFailure(
        new ExpectStatus(GrpcStatus.NOT_FOUND, new StartExchange("iam.cloudeko.dev/Account:accounts/mallory",
            "enrol-password", "")),
        Requirement.EXCHANGE_SUBJECT);
  }
}

package dev.cloudeko.iam.conformance.identifier;

import dev.cloudeko.iam.conformance.AccountModule;
import dev.cloudeko.iam.conformance.Requirement;
import dev.cloudeko.iam.conformance.Summary;
import dev.cloudeko.iam.conformance.condition.CreateAccountOfKind;
import dev.cloudeko.iam.conformance.condition.ExpectStatus;
import io.vertx.grpc.common.GrpcStatus;

@Summary("An account's id is taken once.")
final class AccountId extends AccountModule {

  @Override
  protected void run() {
    prepareAnne();
    callAndStopOnFailure(new ExpectStatus(GrpcStatus.ALREADY_EXISTS, new CreateAccountOfKind("anne", "HUMAN")),
        Requirement.ACCOUNT_ID);
  }
}

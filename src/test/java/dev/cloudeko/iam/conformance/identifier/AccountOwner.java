package dev.cloudeko.iam.conformance.identifier;

import static dev.cloudeko.iam.IamFixture.ANNE;

import dev.cloudeko.iam.conformance.AccountModule;
import dev.cloudeko.iam.conformance.Requirement;
import dev.cloudeko.iam.conformance.Summary;
import dev.cloudeko.iam.conformance.condition.Check;
import dev.cloudeko.iam.conformance.condition.CreateAccountOfKind;
import dev.cloudeko.iam.conformance.condition.ExpectCheckAnswer;
import dev.cloudeko.iam.conformance.condition.ExpectStatus;
import dev.cloudeko.iam.conformance.condition.GetAccount;
import io.vertx.grpc.common.GrpcStatus;

@Summary("An account owns itself and nobody else does.")
final class AccountOwner extends AccountModule {

  @Override
  protected void run() {
    prepareAnne();
    call(new CreateAccountOfKind("mallory", "HUMAN"));
    call(new Check(ANNE, "iam.cloudeko.dev/Account:accounts/anne", "owner"));
    callAndContinueOnFailure(new ExpectCheckAnswer(true), Requirement.ACCOUNT_OWNER);
    callAndContinueOnFailure(
        new ExpectStatus(GrpcStatus.PERMISSION_DENIED, new GetAccount("iam.cloudeko.dev/Account:accounts/mallory",
            "accounts/anne")),
        Requirement.ACCOUNT_OWNER);
  }
}

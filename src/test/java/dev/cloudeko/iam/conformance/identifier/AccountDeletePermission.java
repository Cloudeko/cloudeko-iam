package dev.cloudeko.iam.conformance.identifier;

import static dev.cloudeko.iam.IamFixture.ANNE;

import dev.cloudeko.iam.conformance.AccountModule;
import dev.cloudeko.iam.conformance.Requirement;
import dev.cloudeko.iam.conformance.Summary;
import dev.cloudeko.iam.conformance.condition.CreateAccountOfKind;
import dev.cloudeko.iam.conformance.condition.DeleteAccount;
import dev.cloudeko.iam.conformance.condition.ExpectStatus;
import dev.cloudeko.iam.conformance.condition.GetAccount;
import io.vertx.grpc.common.GrpcStatus;

@Summary("Nobody but its owner deletes an account.")
final class AccountDeletePermission extends AccountModule {

  @Override
  protected void run() {
    prepareAnne();
    call(new CreateAccountOfKind("mallory", "HUMAN"));
    callAndStopOnFailure(
        new ExpectStatus(GrpcStatus.PERMISSION_DENIED, new DeleteAccount("iam.cloudeko.dev/Account:accounts/mallory",
            "accounts/anne")),
        Requirement.ACCOUNT_DELETE);
    callAndStopOnFailure(new GetAccount(ANNE, "accounts/anne"), Requirement.ACCOUNT_DELETE);
  }
}

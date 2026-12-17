package dev.cloudeko.iam.conformance.password;

import dev.cloudeko.iam.conformance.AccountModule;
import dev.cloudeko.iam.conformance.Requirement;
import dev.cloudeko.iam.conformance.Summary;
import dev.cloudeko.iam.conformance.condition.CreateAccount;
import dev.cloudeko.iam.conformance.condition.ExpectStatus;
import dev.cloudeko.iam.conformance.condition.SignIn;
import io.vertx.grpc.common.GrpcStatus;

@Summary("A password of another account does not sign in to this one.")
final class PasswordOfOtherAccount extends AccountModule {

  @Override
  protected void run() {
    prepareAnne();
    call(new CreateAccount("bob", "bob@acme.dev", "another long passphrase"));
    callAndContinueOnFailure(new ExpectStatus(GrpcStatus.PERMISSION_DENIED, new SignIn(EMAIL, "another long passphrase")),
        Requirement.PASSWORD_ACCOUNT);
    callAndContinueOnFailure(new ExpectStatus(GrpcStatus.PERMISSION_DENIED, new SignIn("bob@acme.dev", PASSWORD)),
        Requirement.PASSWORD_ACCOUNT);
  }
}

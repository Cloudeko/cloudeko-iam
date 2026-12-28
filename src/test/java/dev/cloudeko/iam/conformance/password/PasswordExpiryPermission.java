package dev.cloudeko.iam.conformance.password;

import static dev.cloudeko.iam.IamFixture.ANNE;
import static dev.cloudeko.iam.IamFixture.BOB;

import dev.cloudeko.iam.conformance.AccountModule;
import dev.cloudeko.iam.conformance.Requirement;
import dev.cloudeko.iam.conformance.Summary;
import dev.cloudeko.iam.conformance.condition.CreateAccount;
import dev.cloudeko.iam.conformance.condition.ExpectPasswordExpiry;
import dev.cloudeko.iam.conformance.condition.ExpectStatus;
import dev.cloudeko.iam.conformance.condition.ExpirePassword;
import dev.cloudeko.iam.conformance.condition.SignIn;
import io.vertx.grpc.common.GrpcStatus;

@Summary("Only who administers an account makes its password expire, and no other password does.")
final class PasswordExpiryPermission extends AccountModule {

  @Override
  protected void run() {
    prepareAnne();
    call(new CreateAccount("bob", "bob@acme.dev", "the password of bob"));
    callAndContinueOnFailure(new ExpectStatus(GrpcStatus.PERMISSION_DENIED, new ExpirePassword(BOB, "accounts/anne")),
        Requirement.PASSWORD_EXPIRY);
    callAndContinueOnFailure(new SignIn(EMAIL, PASSWORD), Requirement.PASSWORD_EXPIRY);
    callAndStopOnFailure(new ExpirePassword(ANNE, "accounts/anne"), Requirement.PASSWORD_EXPIRY);
    callAndContinueOnFailure(new ExpectPasswordExpiry("accounts/bob", false), Requirement.PASSWORD_EXPIRY);
    callAndContinueOnFailure(new SignIn("bob@acme.dev", "the password of bob"), Requirement.PASSWORD_EXPIRY);
  }
}

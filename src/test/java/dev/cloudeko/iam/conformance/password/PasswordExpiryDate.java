package dev.cloudeko.iam.conformance.password;

import static dev.cloudeko.iam.IamFixture.ANNE;

import dev.cloudeko.iam.conformance.AccountModule;
import dev.cloudeko.iam.conformance.Requirement;
import dev.cloudeko.iam.conformance.Summary;
import dev.cloudeko.iam.conformance.condition.ExpectPasswordExpiry;
import dev.cloudeko.iam.conformance.condition.ExpirePassword;
import dev.cloudeko.iam.conformance.condition.MovePasswordExpiry;
import dev.cloudeko.iam.conformance.condition.SignIn;
import java.time.Duration;

@Summary("A password signs in until its expiry.")
final class PasswordExpiryDate extends AccountModule {

  @Override
  protected void run() {
    prepareAnne();
    call(new ExpirePassword(ANNE, "accounts/anne"));
    call(new MovePasswordExpiry("accounts/anne", Duration.ofHours(1)));
    callAndContinueOnFailure(new ExpectPasswordExpiry("accounts/anne", false), Requirement.PASSWORD_EXPIRY);
    callAndContinueOnFailure(new SignIn(EMAIL, PASSWORD), Requirement.PASSWORD_EXPIRY);
  }
}

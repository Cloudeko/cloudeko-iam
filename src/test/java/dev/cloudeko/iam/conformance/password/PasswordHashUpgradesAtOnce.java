package dev.cloudeko.iam.conformance.password;

import dev.cloudeko.iam.conformance.AccountModule;
import dev.cloudeko.iam.conformance.Requirement;
import dev.cloudeko.iam.conformance.Summary;
import dev.cloudeko.iam.conformance.condition.ExpectPasswordHash;
import dev.cloudeko.iam.conformance.condition.SignIn;
import dev.cloudeko.iam.conformance.condition.SignInAtOnce;
import dev.cloudeko.iam.conformance.condition.StorePasswordHash;

@Summary("Sign-ins at once that all replace an outdated hash all sign in.")
final class PasswordHashUpgradesAtOnce extends AccountModule {

  @Override
  protected void run() {
    prepareAnne();
    call(new StorePasswordHash("accounts/anne", PasswordHashUpgrade.OUTDATED_HASH));
    callAndStopOnFailure(new SignInAtOnce(EMAIL, PASSWORD, 4), Requirement.PASSWORD_HASH);
    callAndContinueOnFailure(new ExpectPasswordHash("accounts/anne", PasswordHashUpgrade.CURRENT_PARAMETERS),
        Requirement.PASSWORD_HASH);
    callAndContinueOnFailure(new SignIn(EMAIL, PASSWORD), Requirement.PASSWORD_HASH);
  }
}

package dev.cloudeko.iam.conformance.provider;

import static dev.cloudeko.iam.IamFixture.ANNE;

import dev.cloudeko.iam.conformance.Requirement;
import dev.cloudeko.iam.conformance.Summary;
import dev.cloudeko.iam.conformance.condition.ExpectSessionIssue;
import dev.cloudeko.iam.conformance.condition.ExpirePassword;
import dev.cloudeko.iam.conformance.condition.MovePasswordExpiry;
import dev.cloudeko.iam.conformance.condition.SignInAtProvider;
import dev.cloudeko.iam.conformance.condition.StartExchange;
import java.time.Duration;

@Summary("A provider account signs in to an account whose password has expired.")
final class ProviderSignInWithExpiredPassword extends ProviderModule {

  @Override
  protected void run() {
    prepareAnne();
    call(new StartExchange(ANNE, "link-provider", ""));
    call(new SignInAtProvider("oauth", "anne-at-provider"));
    call(new ExpirePassword(ANNE, "accounts/anne"));
    call(new MovePasswordExpiry("accounts/anne", Duration.ofMinutes(-1)));
    call(new StartExchange("", "sign-in-at-provider", ""));
    callAndStopOnFailure(new SignInAtProvider("oauth", "anne-at-provider"), Requirement.PASSWORD_EXPIRY);
    callAndStopOnFailure(new ExpectSessionIssue(), Requirement.PASSWORD_EXPIRY);
  }
}

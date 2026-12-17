package dev.cloudeko.iam.conformance.session;

import static dev.cloudeko.iam.IamFixture.ANNE;

import dev.cloudeko.iam.conformance.Requirement;
import dev.cloudeko.iam.conformance.Summary;
import dev.cloudeko.iam.conformance.condition.Authenticate;
import dev.cloudeko.iam.conformance.condition.ExpectPrincipal;
import java.time.Duration;

@Summary("A session token gives its principal: the subject, the account, the session and the expiry.")
final class SessionPrincipal extends SessionModule {

  @Override
  protected void run() {
    signIn();
    call(new Authenticate());
    callAndStopOnFailure(new ExpectPrincipal(ANNE, "accounts/anne", Duration.ofDays(30)), Requirement.SESSION_PRINCIPAL);
  }
}

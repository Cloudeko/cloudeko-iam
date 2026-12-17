package dev.cloudeko.iam.conformance.session;

import dev.cloudeko.iam.conformance.Requirement;
import dev.cloudeko.iam.conformance.Summary;
import dev.cloudeko.iam.conformance.condition.ExpectSpentRefreshRefusal;
import dev.cloudeko.iam.conformance.condition.Refresh;

@Summary("A refresh token works once; one that comes back after its trade ends the session.")
final class RefreshReuse extends SessionModule {

  @Override
  protected void run() {
    signIn();
    call(new Refresh());
    callAndStopOnFailure(new ExpectSpentRefreshRefusal(), Requirement.SESSION_REFRESH_REUSE);
  }
}

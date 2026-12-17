package dev.cloudeko.iam.conformance.session;

import dev.cloudeko.iam.conformance.Requirement;
import dev.cloudeko.iam.conformance.Summary;
import dev.cloudeko.iam.conformance.condition.Authenticate;
import dev.cloudeko.iam.conformance.condition.Refresh;

@Summary("A refresh trades the refresh token for new tokens, whose access token authenticates.")
final class SessionRefresh extends SessionModule {

  @Override
  protected void run() {
    signIn();
    callAndStopOnFailure(new Refresh(), Requirement.SESSION_REFRESH);
    callAndStopOnFailure(new Authenticate(), Requirement.SESSION_REFRESH);
  }
}

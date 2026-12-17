package dev.cloudeko.iam.conformance.session;

import dev.cloudeko.iam.conformance.Requirement;
import dev.cloudeko.iam.conformance.Summary;
import dev.cloudeko.iam.conformance.condition.ExpectAccessTokenForgeryRefusal;

@Summary("An access token with changed claims or a changed signature does not authenticate.")
final class AccessTokenForgery extends SessionModule {

  @Override
  protected void run() {
    signIn();
    callAndStopOnFailure(new ExpectAccessTokenForgeryRefusal(), Requirement.SESSION_FORGERY);
  }
}

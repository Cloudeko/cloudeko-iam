package dev.cloudeko.iam.conformance.session;

import dev.cloudeko.iam.conformance.Requirement;
import dev.cloudeko.iam.conformance.Summary;
import dev.cloudeko.iam.conformance.condition.ExpectNewToken;

@Summary("Each sign-in issues a token of its own.")
final class TokenPerSignIn extends SessionModule {

  @Override
  protected void run() {
    signIn();
    callAndStopOnFailure(new ExpectNewToken(EMAIL, PASSWORD), Requirement.SESSION_ISSUE);
  }
}

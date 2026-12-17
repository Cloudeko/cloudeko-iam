package dev.cloudeko.iam.conformance.session;

import dev.cloudeko.iam.conformance.Requirement;
import dev.cloudeko.iam.conformance.Summary;
import dev.cloudeko.iam.conformance.condition.ExpectTokenSyntax;

@Summary("Text that is not a token is refused.")
final class TokenSyntax extends SessionModule {

  @Override
  protected void run() {
    signIn();
    callAndStopOnFailure(new ExpectTokenSyntax(), Requirement.SESSION_FORGERY);
  }
}

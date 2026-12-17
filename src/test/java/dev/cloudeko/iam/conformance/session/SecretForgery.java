package dev.cloudeko.iam.conformance.session;

import dev.cloudeko.iam.conformance.Requirement;
import dev.cloudeko.iam.conformance.Summary;
import dev.cloudeko.iam.conformance.condition.ExpectSecretForgeryRefusal;

@Summary("A token with any character of its secret changed is refused.")
final class SecretForgery extends SessionModule {

  @Override
  protected void run() {
    signIn();
    callAndStopOnFailure(new ExpectSecretForgeryRefusal(), Requirement.SESSION_FORGERY);
  }
}

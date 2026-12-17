package dev.cloudeko.iam.conformance.session;

import dev.cloudeko.iam.conformance.Requirement;
import dev.cloudeko.iam.conformance.Summary;
import dev.cloudeko.iam.conformance.condition.ExpectSecretBorrowingRefusal;

@Summary("A token cut short, or with the secret of another session, is refused.")
final class SecretBorrowing extends SessionModule {

  @Override
  protected void run() {
    signIn();
    callAndStopOnFailure(new ExpectSecretBorrowingRefusal(EMAIL, PASSWORD), Requirement.SESSION_FORGERY);
  }
}

package dev.cloudeko.iam.conformance.handler;

import dev.cloudeko.iam.conformance.AccountModule;
import dev.cloudeko.iam.conformance.Requirement;
import dev.cloudeko.iam.conformance.Summary;
import dev.cloudeko.iam.conformance.condition.SignIn;
import dev.cloudeko.iam.conformance.condition.ThrowOnSessionIssue;

@Summary("A handler that throws does not change what happened.")
final class ThrowingHandler extends AccountModule {

  @Override
  protected void run() {
    prepareAnne();
    call(new ThrowOnSessionIssue());
    callAndStopOnFailure(new SignIn(EMAIL, PASSWORD), Requirement.HANDLER_THROW);
  }
}

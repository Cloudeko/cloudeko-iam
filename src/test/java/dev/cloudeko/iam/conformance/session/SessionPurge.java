package dev.cloudeko.iam.conformance.session;

import static dev.cloudeko.iam.IamFixture.ANNE;

import dev.cloudeko.iam.conformance.Requirement;
import dev.cloudeko.iam.conformance.Summary;
import dev.cloudeko.iam.conformance.condition.EndSession;
import dev.cloudeko.iam.conformance.condition.ExpectPurgeCount;
import dev.cloudeko.iam.conformance.condition.Purge;

@Summary("The purge deletes the row of an ended session.")
final class SessionPurge extends SessionModule {

  @Override
  protected void run() {
    signIn();
    call(new EndSession(ANNE));
    call(new Purge());
    callAndStopOnFailure(new ExpectPurgeCount(1), Requirement.PURGE_SESSION);
  }
}

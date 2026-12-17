package dev.cloudeko.iam.conformance.handler;

import static dev.cloudeko.iam.IamFixture.ANNE;

import dev.cloudeko.iam.conformance.AccountModule;
import dev.cloudeko.iam.conformance.Requirement;
import dev.cloudeko.iam.conformance.Summary;
import dev.cloudeko.iam.conformance.condition.EndSession;
import dev.cloudeko.iam.conformance.condition.ExpectSessionObservation;
import dev.cloudeko.iam.conformance.condition.ObserveSessions;
import dev.cloudeko.iam.conformance.condition.SignIn;

@Summary("The handlers of sessions hear of each session that is issued and ended.")
final class SessionObservation extends AccountModule {

  @Override
  protected void run() {
    prepareAnne();
    call(new ObserveSessions());
    call(new SignIn(EMAIL, PASSWORD));
    call(new EndSession(ANNE));
    callAndStopOnFailure(new ExpectSessionObservation(), Requirement.HANDLER_SESSION);
  }
}

package dev.cloudeko.iam.conformance.session;

import dev.cloudeko.iam.conformance.Requirement;
import dev.cloudeko.iam.conformance.Summary;
import dev.cloudeko.iam.conformance.Value;
import dev.cloudeko.iam.conformance.condition.ExpectPurgeCount;
import dev.cloudeko.iam.conformance.condition.ExpectSessionObservation;
import dev.cloudeko.iam.conformance.condition.MakeOlder;
import dev.cloudeko.iam.conformance.condition.ObserveSessions;
import dev.cloudeko.iam.conformance.condition.Purge;
import dev.cloudeko.iam.conformance.condition.SignIn;
import java.time.Duration;

@Summary("The purge deletes the row of a session that idled out, and the handler of ended sessions hears of it.")
final class SessionExpiryPurge extends SessionModule {

  @Override
  protected void run() {
    prepareAnne();
    call(new ObserveSessions());
    call(new SignIn(EMAIL, PASSWORD));
    call(new MakeOlder(Value.SESSION, Duration.ofDays(7)));
    call(new Purge());
    callAndStopOnFailure(new ExpectPurgeCount(1), Requirement.PURGE_SESSION);
    callAndStopOnFailure(new ExpectSessionObservation(), Requirement.HANDLER_SESSION);
  }
}

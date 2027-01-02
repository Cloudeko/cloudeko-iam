package dev.cloudeko.iam.conformance.session;

import static dev.cloudeko.iam.IamFixture.ANNE;

import dev.cloudeko.iam.conformance.Requirement;
import dev.cloudeko.iam.conformance.Summary;
import dev.cloudeko.iam.conformance.Value;
import dev.cloudeko.iam.conformance.condition.ExpectSessionTimes;
import dev.cloudeko.iam.conformance.condition.GetSession;
import dev.cloudeko.iam.conformance.condition.MakeOlder;
import dev.cloudeko.iam.conformance.condition.Refresh;
import java.time.Duration;

@Summary("A session gives the time of its sign-in, of its last refresh, and of its idle expiry.")
final class SessionTimes extends SessionModule {

  @Override
  protected void run() {
    signIn();
    call(new GetSession(ANNE));
    callAndStopOnFailure(new ExpectSessionTimes(Duration.ZERO, Duration.ZERO, Duration.ofDays(7)),
        Requirement.SESSION_TIMES);
    call(new MakeOlder(Value.SESSION, Duration.ofDays(6)));
    call(new Refresh());
    call(new GetSession(ANNE));
    callAndStopOnFailure(new ExpectSessionTimes(Duration.ofDays(6), Duration.ZERO, Duration.ofDays(7)),
        Requirement.SESSION_TIMES);
  }
}

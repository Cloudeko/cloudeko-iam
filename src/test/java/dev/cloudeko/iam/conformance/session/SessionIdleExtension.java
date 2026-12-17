package dev.cloudeko.iam.conformance.session;

import dev.cloudeko.iam.conformance.Requirement;
import dev.cloudeko.iam.conformance.Summary;
import dev.cloudeko.iam.conformance.Value;
import dev.cloudeko.iam.conformance.condition.MakeOlder;
import dev.cloudeko.iam.conformance.condition.Refresh;
import java.time.Duration;

@Summary("Each refresh of a session extends its idle lifetime.")
final class SessionIdleExtension extends SessionModule {

  @Override
  protected void run() {
    signIn();
    for (int week = 0; week < 3; week++) {
      call(new MakeOlder(Value.SESSION, Duration.ofDays(6)));
      callAndStopOnFailure(new Refresh(), Requirement.SESSION_IDLE);
    }
  }
}

package dev.cloudeko.iam.conformance.session;

import dev.cloudeko.iam.conformance.Requirement;
import dev.cloudeko.iam.conformance.Summary;
import dev.cloudeko.iam.conformance.Value;
import dev.cloudeko.iam.conformance.condition.Authenticate;
import dev.cloudeko.iam.conformance.condition.ExpectStatus;
import dev.cloudeko.iam.conformance.condition.MakeOlder;
import dev.cloudeko.iam.conformance.condition.Refresh;
import io.vertx.grpc.common.GrpcStatus;
import java.time.Duration;

@Summary("A session that is refreshed ends at its lifetime all the same.")
final class SessionLifetime extends SessionModule {

  @Override
  protected void run() {
    signIn();
    for (int week = 0; week < 4; week++) {
      call(new MakeOlder(Value.SESSION, Duration.ofDays(6)));
      call(new Refresh());
    }
    call(new MakeOlder(Value.SESSION, Duration.ofDays(6)));
    callAndStopOnFailure(new ExpectStatus(GrpcStatus.UNAUTHENTICATED, new Refresh()), Requirement.SESSION_LIFETIME);
    callAndStopOnFailure(new ExpectStatus(GrpcStatus.UNAUTHENTICATED, new Authenticate()), Requirement.SESSION_LIFETIME);
  }
}

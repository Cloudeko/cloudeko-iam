package dev.cloudeko.iam.conformance.session;

import static dev.cloudeko.iam.IamFixture.ANNE;
import static dev.cloudeko.iam.IamFixture.BOB;

import dev.cloudeko.iam.conformance.Requirement;
import dev.cloudeko.iam.conformance.Summary;
import dev.cloudeko.iam.conformance.Value;
import dev.cloudeko.iam.conformance.condition.Authenticate;
import dev.cloudeko.iam.conformance.condition.ExpectSessionLabels;
import dev.cloudeko.iam.conformance.condition.ExpectSessionTimes;
import dev.cloudeko.iam.conformance.condition.ExpectStatus;
import dev.cloudeko.iam.conformance.condition.ExtendSession;
import dev.cloudeko.iam.conformance.condition.MakeOlder;
import io.vertx.grpc.common.GrpcStatus;
import java.time.Duration;
import java.util.Map;

@Summary("An account extends its session without a refresh token, and sets labels of it.")
final class SessionExtension extends SessionModule {

  @Override
  protected void run() {
    signIn();
    call(new MakeOlder(Value.SESSION, Duration.ofDays(6)));
    callAndStopOnFailure(new ExpectStatus(GrpcStatus.PERMISSION_DENIED, new ExtendSession(BOB, Map.of())),
        Requirement.SESSION_EXTEND);
    callAndStopOnFailure(new ExtendSession(ANNE, Map.of("cookie", "blue")), Requirement.SESSION_EXTEND);
    callAndStopOnFailure(new ExpectSessionTimes(Duration.ofDays(6), Duration.ZERO, Duration.ofDays(7)),
        Requirement.SESSION_EXTEND);
    callAndStopOnFailure(new ExtendSession(ANNE, Map.of("cookie", "green")), Requirement.SESSION_EXTEND);
    call(new Authenticate());
    callAndStopOnFailure(new ExpectSessionLabels(Map.of("cookie", "green")), Requirement.SESSION_EXTEND);
    call(new MakeOlder(Value.SESSION, Duration.ofDays(6)));
    callAndStopOnFailure(new Authenticate(), Requirement.SESSION_EXTEND);
  }
}

package dev.cloudeko.iam.conformance.session;

import static dev.cloudeko.iam.IamFixture.ANNE;

import dev.cloudeko.iam.conformance.Requirement;
import dev.cloudeko.iam.conformance.Summary;
import dev.cloudeko.iam.conformance.Value;
import dev.cloudeko.iam.conformance.condition.ExpectSessions;
import dev.cloudeko.iam.conformance.condition.ExpectStatus;
import dev.cloudeko.iam.conformance.condition.ExtendSession;
import dev.cloudeko.iam.conformance.condition.GetSession;
import dev.cloudeko.iam.conformance.condition.ListSessions;
import dev.cloudeko.iam.conformance.condition.MakeOlder;
import io.vertx.grpc.common.GrpcStatus;
import java.time.Duration;
import java.util.List;
import java.util.Map;

@Summary("A session that idled out is neither read, listed nor extended.")
final class IdleSessionRead extends SessionModule {

  @Override
  protected void run() {
    signIn();
    call(new MakeOlder(Value.SESSION, Duration.ofDays(7)));
    call(new ListSessions(ANNE, "accounts/anne"));
    callAndContinueOnFailure(new ExpectSessions("device", List.of()), Requirement.SESSION_LIST);
    callAndContinueOnFailure(new ExpectStatus(GrpcStatus.PERMISSION_DENIED, new GetSession(ANNE)),
        Requirement.SESSION_READ);
    callAndContinueOnFailure(new ExpectStatus(GrpcStatus.PERMISSION_DENIED, new ExtendSession(ANNE, Map.of())),
        Requirement.SESSION_EXTEND);
  }
}

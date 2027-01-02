package dev.cloudeko.iam.conformance.session;

import static dev.cloudeko.iam.IamFixture.ANNE;
import static dev.cloudeko.iam.IamFixture.BOB;

import dev.cloudeko.iam.conformance.Requirement;
import dev.cloudeko.iam.conformance.Summary;
import dev.cloudeko.iam.conformance.Value;
import dev.cloudeko.iam.conformance.condition.EndSession;
import dev.cloudeko.iam.conformance.condition.ExpectSessions;
import dev.cloudeko.iam.conformance.condition.ExpectStatus;
import dev.cloudeko.iam.conformance.condition.ListSessions;
import dev.cloudeko.iam.conformance.condition.MakeOlder;
import dev.cloudeko.iam.conformance.condition.SignIn;
import io.vertx.grpc.common.GrpcStatus;
import java.time.Duration;
import java.util.List;
import java.util.Map;

@Summary("An account lists its sessions that have not ended, the oldest first, and nobody else does.")
final class SessionList extends SessionModule {

  @Override
  protected void run() {
    prepareAnne();
    call(new SignIn(EMAIL, PASSWORD, Map.of("device", "phone")));
    call(new MakeOlder(Value.SESSION, Duration.ofDays(1)));
    call(new SignIn(EMAIL, PASSWORD, Map.of("device", "laptop")));
    call(new ListSessions(ANNE, "accounts/anne"));
    callAndContinueOnFailure(new ExpectSessions("device", List.of("phone", "laptop")), Requirement.SESSION_LIST);
    callAndContinueOnFailure(new ExpectStatus(GrpcStatus.PERMISSION_DENIED, new ListSessions(BOB, "accounts/anne")),
        Requirement.SESSION_LIST);
    call(new EndSession(ANNE));
    call(new ListSessions(ANNE, "accounts/anne"));
    callAndContinueOnFailure(new ExpectSessions("device", List.of("phone")), Requirement.SESSION_LIST);
  }
}

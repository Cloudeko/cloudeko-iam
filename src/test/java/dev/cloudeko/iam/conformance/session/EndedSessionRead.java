package dev.cloudeko.iam.conformance.session;

import static dev.cloudeko.iam.IamFixture.ANNE;

import dev.cloudeko.iam.conformance.Requirement;
import dev.cloudeko.iam.conformance.Summary;
import dev.cloudeko.iam.conformance.condition.EndSession;
import dev.cloudeko.iam.conformance.condition.ExpectStatus;
import dev.cloudeko.iam.conformance.condition.ExtendSession;
import dev.cloudeko.iam.conformance.condition.GetSession;
import io.vertx.grpc.common.GrpcStatus;
import java.util.Map;

@Summary("A session that ended is neither read nor extended.")
final class EndedSessionRead extends SessionModule {

  @Override
  protected void run() {
    signIn();
    call(new EndSession(ANNE));
    callAndContinueOnFailure(new ExpectStatus(GrpcStatus.PERMISSION_DENIED, new GetSession(ANNE)),
        Requirement.SESSION_READ);
    callAndContinueOnFailure(new ExpectStatus(GrpcStatus.PERMISSION_DENIED, new ExtendSession(ANNE, Map.of())),
        Requirement.SESSION_EXTEND);
  }
}

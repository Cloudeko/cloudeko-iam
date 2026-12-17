package dev.cloudeko.iam.conformance.session;

import static dev.cloudeko.iam.IamFixture.ANNE;

import dev.cloudeko.iam.conformance.Requirement;
import dev.cloudeko.iam.conformance.Summary;
import dev.cloudeko.iam.conformance.condition.EndSession;
import dev.cloudeko.iam.conformance.condition.ExpectStatus;
import dev.cloudeko.iam.conformance.condition.Refresh;
import io.vertx.grpc.common.GrpcStatus;

@Summary("The refresh token of a session that its account ends is refused.")
final class RefreshOfEndedSession extends SessionModule {

  @Override
  protected void run() {
    signIn();
    call(new EndSession(ANNE));
    callAndStopOnFailure(new ExpectStatus(GrpcStatus.UNAUTHENTICATED, new Refresh()), Requirement.SESSION_END);
  }
}

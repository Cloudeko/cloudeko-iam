package dev.cloudeko.iam.conformance.session;

import static dev.cloudeko.iam.IamFixture.BOB;

import dev.cloudeko.iam.conformance.Requirement;
import dev.cloudeko.iam.conformance.Summary;
import dev.cloudeko.iam.conformance.condition.Authenticate;
import dev.cloudeko.iam.conformance.condition.EndSession;
import dev.cloudeko.iam.conformance.condition.ExpectStatus;
import io.vertx.grpc.common.GrpcStatus;

@Summary("Another account does not end a session.")
final class ForeignSessionEnd extends SessionModule {

  @Override
  protected void run() {
    signIn();
    callAndStopOnFailure(new ExpectStatus(GrpcStatus.PERMISSION_DENIED, new EndSession(BOB)), Requirement.SESSION_OWNER);
    callAndStopOnFailure(new Authenticate(), Requirement.SESSION_OWNER);
  }
}

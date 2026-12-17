package dev.cloudeko.iam.conformance.session;

import static dev.cloudeko.iam.IamFixture.ANNE;
import static dev.cloudeko.iam.IamFixture.BOB;

import dev.cloudeko.iam.conformance.Requirement;
import dev.cloudeko.iam.conformance.Summary;
import dev.cloudeko.iam.conformance.condition.Authenticate;
import dev.cloudeko.iam.conformance.condition.ExpectSessionRead;
import dev.cloudeko.iam.conformance.condition.ExpectStatus;
import dev.cloudeko.iam.conformance.condition.GetSession;
import io.vertx.grpc.common.GrpcStatus;

@Summary("A session is read by its account, and by nobody else.")
final class SessionRead extends SessionModule {

  @Override
  protected void run() {
    signIn();
    call(new Authenticate());
    call(new GetSession(ANNE));
    callAndContinueOnFailure(new ExpectSessionRead("accounts/anne"), Requirement.SESSION_READ);
    callAndContinueOnFailure(new ExpectStatus(GrpcStatus.PERMISSION_DENIED, new GetSession(BOB)), Requirement.SESSION_READ);
  }
}

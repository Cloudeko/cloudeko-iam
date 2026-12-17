package dev.cloudeko.iam.conformance.session;

import dev.cloudeko.iam.conformance.Requirement;
import dev.cloudeko.iam.conformance.Summary;
import dev.cloudeko.iam.conformance.Value;
import dev.cloudeko.iam.conformance.condition.Authenticate;
import dev.cloudeko.iam.conformance.condition.ExpectStatus;
import dev.cloudeko.iam.conformance.condition.MakeOlder;
import io.vertx.grpc.common.GrpcStatus;
import java.time.Duration;

@Summary("An unused session ends after its idle lifetime.")
final class SessionIdleLifetime extends SessionModule {

  @Override
  protected void run() {
    signIn();
    call(new MakeOlder(Value.SESSION, Duration.ofDays(7)));
    callAndStopOnFailure(new ExpectStatus(GrpcStatus.UNAUTHENTICATED, new Authenticate()), Requirement.SESSION_IDLE);
  }
}

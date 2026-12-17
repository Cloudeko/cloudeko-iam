package dev.cloudeko.iam.conformance.code;

import dev.cloudeko.iam.conformance.Requirement;
import dev.cloudeko.iam.conformance.Summary;
import dev.cloudeko.iam.conformance.condition.AnswerCode;
import dev.cloudeko.iam.conformance.condition.AnswerPassword;
import dev.cloudeko.iam.conformance.condition.Authenticate;
import dev.cloudeko.iam.conformance.condition.ExpectStatus;
import dev.cloudeko.iam.conformance.condition.SignIn;
import dev.cloudeko.iam.conformance.condition.StartExchange;
import io.vertx.grpc.common.GrpcStatus;

@Summary("A recovery sets a new password and ends every session.")
final class Recovery extends RecoveryModule {

  @Override
  protected void run() {
    prepareVerifiedAnne();
    call(new SignIn(EMAIL, PASSWORD));
    call(new StartExchange("", "recover", EMAIL));
    callAndStopOnFailure(new AnswerCode(), Requirement.RECOVERY_PASSWORD);
    callAndStopOnFailure(new AnswerPassword("a brand new passphrase"), Requirement.RECOVERY_PASSWORD);
    callAndContinueOnFailure(new ExpectStatus(GrpcStatus.UNAUTHENTICATED, new Authenticate()), Requirement.RECOVERY_PASSWORD);
    callAndContinueOnFailure(new ExpectStatus(GrpcStatus.PERMISSION_DENIED, new SignIn(EMAIL, PASSWORD)),
        Requirement.RECOVERY_PASSWORD);
    callAndContinueOnFailure(new SignIn(EMAIL, "a brand new passphrase"), Requirement.RECOVERY_PASSWORD);
  }
}

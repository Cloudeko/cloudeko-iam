package dev.cloudeko.iam.conformance.code;

import dev.cloudeko.iam.conformance.Requirement;
import dev.cloudeko.iam.conformance.Summary;
import dev.cloudeko.iam.conformance.condition.AnswerPassword;
import dev.cloudeko.iam.conformance.condition.ExpectStatus;
import dev.cloudeko.iam.conformance.condition.SignIn;
import dev.cloudeko.iam.conformance.condition.StartExchange;
import io.vertx.grpc.common.GrpcStatus;

@Summary("A recovery does not enrol a password before the code is proven.")
final class RecoveryCodeFirst extends RecoveryModule {

  @Override
  protected void run() {
    prepareVerifiedAnne();
    call(new StartExchange("", "recover", EMAIL));
    callAndContinueOnFailure(new ExpectStatus(GrpcStatus.INVALID_ARGUMENT, new AnswerPassword("a brand new passphrase")),
        Requirement.RECOVERY_PASSWORD);
    callAndContinueOnFailure(new SignIn(EMAIL, PASSWORD), Requirement.RECOVERY_PASSWORD);
  }
}

package dev.cloudeko.iam.conformance.code;

import dev.cloudeko.iam.conformance.Requirement;
import dev.cloudeko.iam.conformance.Summary;
import dev.cloudeko.iam.conformance.condition.AnswerWrongCode;
import dev.cloudeko.iam.conformance.condition.ExpectStatus;
import dev.cloudeko.iam.conformance.condition.SignIn;
import dev.cloudeko.iam.conformance.condition.StartExchange;
import io.vertx.grpc.common.GrpcStatus;

@Summary("A wrong code of a recovery leaves the password as it was.")
final class RecoveryWrongCode extends RecoveryModule {

  @Override
  protected void run() {
    prepareVerifiedAnne();
    call(new StartExchange("", "recover", EMAIL));
    callAndContinueOnFailure(new ExpectStatus(GrpcStatus.PERMISSION_DENIED, new AnswerWrongCode()),
        Requirement.RECOVERY_PASSWORD);
    callAndContinueOnFailure(new SignIn(EMAIL, PASSWORD), Requirement.RECOVERY_PASSWORD);
  }
}

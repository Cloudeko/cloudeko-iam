package dev.cloudeko.iam.conformance.code;

import static dev.cloudeko.iam.IamFixture.ANNE;

import dev.cloudeko.iam.conformance.Requirement;
import dev.cloudeko.iam.conformance.Summary;
import dev.cloudeko.iam.conformance.condition.AddIdentifier;
import dev.cloudeko.iam.conformance.condition.AnswerCodeText;
import dev.cloudeko.iam.conformance.condition.ExpectNoDelivery;
import dev.cloudeko.iam.conformance.condition.ExpectStatus;
import dev.cloudeko.iam.conformance.condition.StartExchange;
import io.vertx.grpc.common.GrpcStatus;

@Summary("An address that is not verified gets no recovery code.")
final class RecoveryWithoutVerification extends RecoveryModule {

  @Override
  protected void run() {
    prepareVerifiedAnne();
    call(new AddIdentifier(ANNE, "accounts/anne", "email", "anne@home.example"));
    call(new StartExchange("", "recover", "anne@home.example"));
    callAndContinueOnFailure(new ExpectNoDelivery(), Requirement.RECOVERY_ADDRESS);
    callAndContinueOnFailure(new ExpectStatus(GrpcStatus.PERMISSION_DENIED, new AnswerCodeText("000000")),
        Requirement.RECOVERY_ADDRESS);
  }
}

package dev.cloudeko.iam.conformance.factor;

import dev.cloudeko.iam.conformance.AccountModule;
import dev.cloudeko.iam.conformance.Requirement;
import dev.cloudeko.iam.conformance.Summary;
import dev.cloudeko.iam.conformance.Value;
import dev.cloudeko.iam.conformance.condition.AnswerTotp;
import dev.cloudeko.iam.conformance.condition.ExpectSessionIssue;
import dev.cloudeko.iam.conformance.condition.ExpectStatus;
import io.vertx.grpc.common.GrpcStatus;

@Summary("A code from one step either side is taken, and from two steps is not.")
final class TotpWindow extends AccountModule {

  @Override
  protected void run() {
    prepareAnne();
    enrolTotp();
    passPasswordStage();
    callAndContinueOnFailure(new ExpectStatus(GrpcStatus.PERMISSION_DENIED, new AnswerTotp(Value.TOTP_SECRET, -2)),
        Requirement.TOTP_WINDOW);
    passPasswordStage();
    callAndContinueOnFailure(new ExpectStatus(GrpcStatus.PERMISSION_DENIED, new AnswerTotp(Value.TOTP_SECRET, 2)),
        Requirement.TOTP_WINDOW);
    passPasswordStage();
    callAndStopOnFailure(new AnswerTotp(Value.TOTP_SECRET, 1), Requirement.TOTP_WINDOW);
    callAndStopOnFailure(new ExpectSessionIssue(), Requirement.TOTP_WINDOW);
  }
}

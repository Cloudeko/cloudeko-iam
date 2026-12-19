package dev.cloudeko.iam.conformance.factor;

import dev.cloudeko.iam.conformance.AccountModule;
import dev.cloudeko.iam.conformance.Requirement;
import dev.cloudeko.iam.conformance.Summary;
import dev.cloudeko.iam.conformance.Value;
import dev.cloudeko.iam.conformance.condition.AnswerTotp;
import dev.cloudeko.iam.conformance.condition.ExpectStatus;
import dev.cloudeko.iam.conformance.condition.ReplayTotp;
import io.vertx.grpc.common.GrpcStatus;

@Summary("A code is taken once, and an older code after it is not.")
final class TotpReplay extends AccountModule {

  @Override
  protected void run() {
    prepareAnne();
    enrolTotp();
    passPasswordStage();
    call(new AnswerTotp(Value.TOTP_SECRET, 0));
    passPasswordStage();
    callAndContinueOnFailure(new ExpectStatus(GrpcStatus.PERMISSION_DENIED, new ReplayTotp(Value.TOTP_SECRET, 0)),
        Requirement.TOTP_REPLAY);
    passPasswordStage();
    callAndContinueOnFailure(new ExpectStatus(GrpcStatus.PERMISSION_DENIED, new ReplayTotp(Value.TOTP_SECRET, -1)),
        Requirement.TOTP_REPLAY);
  }
}

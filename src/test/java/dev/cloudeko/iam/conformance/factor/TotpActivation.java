package dev.cloudeko.iam.conformance.factor;

import static dev.cloudeko.iam.IamFixture.ANNE;

import dev.cloudeko.iam.conformance.AccountModule;
import dev.cloudeko.iam.conformance.Requirement;
import dev.cloudeko.iam.conformance.Summary;
import dev.cloudeko.iam.conformance.Value;
import dev.cloudeko.iam.conformance.condition.AnswerTotp;
import dev.cloudeko.iam.conformance.condition.AnswerTotpText;
import dev.cloudeko.iam.conformance.condition.ExpectStatus;
import dev.cloudeko.iam.conformance.condition.KeepTotpSecret;
import dev.cloudeko.iam.conformance.condition.StartExchange;
import io.vertx.grpc.common.GrpcStatus;

@Summary("A wrong first code activates nothing.")
final class TotpActivation extends AccountModule {

  @Override
  protected void run() {
    prepareAnne();
    call(new StartExchange(ANNE, "enrol-totp", ""));
    call(new KeepTotpSecret(Value.TOTP_SECRET));
    callAndStopOnFailure(new ExpectStatus(GrpcStatus.PERMISSION_DENIED, new AnswerTotpText("000000")),
        Requirement.TOTP_ACTIVATION);
    passPasswordStage();
    callAndStopOnFailure(new ExpectStatus(GrpcStatus.PERMISSION_DENIED, new AnswerTotp(Value.TOTP_SECRET, 0)),
        Requirement.TOTP_ACTIVATION);
  }
}

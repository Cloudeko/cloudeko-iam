package dev.cloudeko.iam.conformance.factor;

import static dev.cloudeko.iam.IamFixture.ANNE;

import dev.cloudeko.iam.conformance.AccountModule;
import dev.cloudeko.iam.conformance.Requirement;
import dev.cloudeko.iam.conformance.Summary;
import dev.cloudeko.iam.conformance.Value;
import dev.cloudeko.iam.conformance.condition.AnswerRecoveryCode;
import dev.cloudeko.iam.conformance.condition.EnrolRecoveryCodes;
import dev.cloudeko.iam.conformance.condition.ExpectSessionIssue;
import dev.cloudeko.iam.conformance.condition.ExpectStatus;
import io.vertx.grpc.common.GrpcStatus;

@Summary("New recovery codes replace the old ones.")
final class RecoveryCodeReplacement extends AccountModule {

  @Override
  protected void run() {
    prepareAnne();
    call(new EnrolRecoveryCodes(ANNE, Value.OTHER_RECOVERY_CODES));
    call(new EnrolRecoveryCodes(ANNE, Value.RECOVERY_CODES));
    passPasswordStage();
    callAndContinueOnFailure(new ExpectStatus(GrpcStatus.PERMISSION_DENIED, new AnswerRecoveryCode(
        Value.OTHER_RECOVERY_CODES, 0)), Requirement.RECOVERY_CODES);
    passPasswordStage();
    callAndStopOnFailure(new AnswerRecoveryCode(Value.RECOVERY_CODES, 0), Requirement.RECOVERY_CODES);
    callAndStopOnFailure(new ExpectSessionIssue(), Requirement.RECOVERY_CODES);
  }
}

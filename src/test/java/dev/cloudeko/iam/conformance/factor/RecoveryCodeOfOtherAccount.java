package dev.cloudeko.iam.conformance.factor;

import static dev.cloudeko.iam.IamFixture.ANNE;

import dev.cloudeko.iam.conformance.AccountModule;
import dev.cloudeko.iam.conformance.Requirement;
import dev.cloudeko.iam.conformance.Summary;
import dev.cloudeko.iam.conformance.Value;
import dev.cloudeko.iam.conformance.condition.AnswerRecoveryCode;
import dev.cloudeko.iam.conformance.condition.CreateAccount;
import dev.cloudeko.iam.conformance.condition.EnrolRecoveryCodes;
import dev.cloudeko.iam.conformance.condition.ExpectStatus;
import io.vertx.grpc.common.GrpcStatus;

@Summary("A recovery code of another account is wrong.")
final class RecoveryCodeOfOtherAccount extends AccountModule {

  @Override
  protected void run() {
    prepareAnne();
    call(new CreateAccount("bob", "bob@acme.dev", "another long passphrase"));
    call(new EnrolRecoveryCodes("iam.cloudeko.dev/Account:accounts/bob", Value.OTHER_RECOVERY_CODES));
    call(new EnrolRecoveryCodes(ANNE, Value.RECOVERY_CODES));
    passPasswordStage();
    callAndStopOnFailure(new ExpectStatus(GrpcStatus.PERMISSION_DENIED, new AnswerRecoveryCode(
        Value.OTHER_RECOVERY_CODES, 0)), Requirement.RECOVERY_CODES);
  }
}

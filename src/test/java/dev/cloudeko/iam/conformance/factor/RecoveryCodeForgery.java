package dev.cloudeko.iam.conformance.factor;

import static dev.cloudeko.iam.IamFixture.ANNE;

import dev.cloudeko.iam.conformance.AccountModule;
import dev.cloudeko.iam.conformance.Requirement;
import dev.cloudeko.iam.conformance.Summary;
import dev.cloudeko.iam.conformance.Value;
import dev.cloudeko.iam.conformance.condition.EnrolRecoveryCodes;
import dev.cloudeko.iam.conformance.condition.ExpectRecoveryCodeForgeryRefusal;

@Summary("A recovery code that was not issued is wrong.")
final class RecoveryCodeForgery extends AccountModule {

  @Override
  protected void run() {
    prepareAnne();
    call(new EnrolRecoveryCodes(ANNE, Value.RECOVERY_CODES));
    callAndStopOnFailure(new ExpectRecoveryCodeForgeryRefusal(EMAIL, PASSWORD), Requirement.RECOVERY_CODES);
  }
}

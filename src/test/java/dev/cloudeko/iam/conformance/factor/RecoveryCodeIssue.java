package dev.cloudeko.iam.conformance.factor;

import static dev.cloudeko.iam.IamFixture.ANNE;

import dev.cloudeko.iam.conformance.AccountModule;
import dev.cloudeko.iam.conformance.Requirement;
import dev.cloudeko.iam.conformance.Summary;
import dev.cloudeko.iam.conformance.Value;
import dev.cloudeko.iam.conformance.condition.EnrolRecoveryCodes;
import dev.cloudeko.iam.conformance.condition.ExpectRecoveryCodes;

@Summary("An enrolment issues ten different recovery codes.")
final class RecoveryCodeIssue extends AccountModule {

  @Override
  protected void run() {
    prepareAnne();
    callAndStopOnFailure(new EnrolRecoveryCodes(ANNE, Value.RECOVERY_CODES), Requirement.RECOVERY_CODES);
    callAndStopOnFailure(new ExpectRecoveryCodes(10), Requirement.RECOVERY_CODES);
  }
}

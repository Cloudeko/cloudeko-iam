package dev.cloudeko.iam.conformance.agreement;

import dev.cloudeko.iam.conformance.Requirement;
import dev.cloudeko.iam.conformance.Summary;
import dev.cloudeko.iam.conformance.condition.BuildAgreementWorld;
import dev.cloudeko.iam.conformance.condition.ExpectCheckAgreement;

@Summary("A check agrees with OpenFGA on every relation.")
final class CheckAgreement extends AgreementModule {

  @Override
  protected void run() {
    call(new BuildAgreementWorld());
    callAndStopOnFailure(new ExpectCheckAgreement(), Requirement.AGREEMENT_CHECK);
  }
}

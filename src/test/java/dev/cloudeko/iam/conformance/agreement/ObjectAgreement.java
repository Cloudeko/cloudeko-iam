package dev.cloudeko.iam.conformance.agreement;

import dev.cloudeko.iam.conformance.Requirement;
import dev.cloudeko.iam.conformance.Summary;
import dev.cloudeko.iam.conformance.condition.BuildAgreementWorld;
import dev.cloudeko.iam.conformance.condition.ExpectObjectAgreement;

@Summary("A list of objects is exactly what OpenFGA allows.")
final class ObjectAgreement extends AgreementModule {

  @Override
  protected void run() {
    call(new BuildAgreementWorld());
    callAndStopOnFailure(new ExpectObjectAgreement(), Requirement.AGREEMENT_LIST);
  }
}

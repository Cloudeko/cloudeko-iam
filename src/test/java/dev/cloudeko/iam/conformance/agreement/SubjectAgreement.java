package dev.cloudeko.iam.conformance.agreement;

import dev.cloudeko.iam.conformance.Requirement;
import dev.cloudeko.iam.conformance.Summary;
import dev.cloudeko.iam.conformance.condition.BuildAgreementWorld;
import dev.cloudeko.iam.conformance.condition.ExpectSubjectAgreement;

@Summary("The subjects of a permission are exactly OpenFGA's users.")
final class SubjectAgreement extends AgreementModule {

  @Override
  protected void run() {
    call(new BuildAgreementWorld());
    callAndStopOnFailure(new ExpectSubjectAgreement(), Requirement.AGREEMENT_SUBJECTS);
  }
}

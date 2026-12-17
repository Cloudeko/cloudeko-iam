package dev.cloudeko.iam.conformance.agreement;

import dev.cloudeko.iam.conformance.ConformanceModule;
import dev.cloudeko.iam.conformance.Plan;
import java.util.List;
import java.util.function.Supplier;

/**
 * The plan of agreement: Cloudeko IAM answers as OpenFGA does, on a world of resources and grants that both hold.
 */
public final class AgreementPlan implements Plan {

  @Override
  public String name() {
    return "agreement";
  }

  @Override
  public List<Supplier<ConformanceModule>> modules() {
    return List.<Supplier<ConformanceModule>> of(CheckAgreement::new, ObjectAgreement::new, SubjectAgreement::new);
  }
}

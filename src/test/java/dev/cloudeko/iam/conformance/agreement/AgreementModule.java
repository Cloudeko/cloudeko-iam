package dev.cloudeko.iam.conformance.agreement;

import dev.cloudeko.iam.conformance.CodeDelivery;
import dev.cloudeko.iam.conformance.ConformanceModule;
import dev.cloudeko.iam.conformance.Variant;

/**
 * A scenario of agreement with OpenFGA. It asks nothing of codes, so it runs in the variant that gets them from
 * responses only, over each transport.
 */
abstract class AgreementModule extends ConformanceModule {

  @Override
  public boolean appliesTo(Variant variant) {
    return variant.delivery() == CodeDelivery.RESPONSE;
  }
}

package dev.cloudeko.iam.conformance.factor;

import static dev.cloudeko.iam.IamFixture.ANNE;

import dev.cloudeko.iam.conformance.AccountModule;
import dev.cloudeko.iam.conformance.Requirement;
import dev.cloudeko.iam.conformance.Summary;
import dev.cloudeko.iam.conformance.condition.ExpectTotpProvisioning;
import dev.cloudeko.iam.conformance.condition.StartExchange;

@Summary("The provisioning URI names the issuer, SHA-1, six digits and thirty seconds.")
final class TotpProvisioningUri extends AccountModule {

  @Override
  protected void run() {
    prepareAnne();
    call(new StartExchange(ANNE, "enrol-totp", ""));
    callAndStopOnFailure(new ExpectTotpProvisioning("Acme"), Requirement.TOTP_PROVISIONING);
  }
}

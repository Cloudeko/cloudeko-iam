package dev.cloudeko.iam.conformance.password;

import dev.cloudeko.iam.conformance.AccountModule;
import dev.cloudeko.iam.conformance.Requirement;
import dev.cloudeko.iam.conformance.Summary;
import dev.cloudeko.iam.conformance.condition.SignIn;

@Summary("An email address signs in however it is cased or padded.")
final class AddressNormalization extends AccountModule {

  @Override
  protected void run() {
    prepareAnne();
    callAndStopOnFailure(new SignIn("  Anne@ACME.dev ", PASSWORD), Requirement.PASSWORD_SIGN_IN);
  }
}

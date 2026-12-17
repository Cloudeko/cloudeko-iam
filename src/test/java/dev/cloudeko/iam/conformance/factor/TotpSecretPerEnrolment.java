package dev.cloudeko.iam.conformance.factor;

import static dev.cloudeko.iam.IamFixture.ANNE;

import dev.cloudeko.iam.conformance.AccountModule;
import dev.cloudeko.iam.conformance.Requirement;
import dev.cloudeko.iam.conformance.Summary;
import dev.cloudeko.iam.conformance.Value;
import dev.cloudeko.iam.conformance.condition.ExpectDifferentSecrets;
import dev.cloudeko.iam.conformance.condition.KeepTotpSecret;
import dev.cloudeko.iam.conformance.condition.StartExchange;

@Summary("Each enrolment gets its own secret.")
final class TotpSecretPerEnrolment extends AccountModule {

  @Override
  protected void run() {
    prepareAnne();
    call(new StartExchange(ANNE, "enrol-totp", ""));
    call(new KeepTotpSecret(Value.OTHER_TOTP_SECRET));
    call(new StartExchange(ANNE, "enrol-totp", ""));
    call(new KeepTotpSecret(Value.TOTP_SECRET));
    callAndStopOnFailure(new ExpectDifferentSecrets(), Requirement.TOTP_PROVISIONING);
  }
}

package dev.cloudeko.iam.conformance.factor;

import static dev.cloudeko.iam.IamFixture.ANNE;

import dev.cloudeko.iam.conformance.AccountModule;
import dev.cloudeko.iam.conformance.Requirement;
import dev.cloudeko.iam.conformance.Summary;
import dev.cloudeko.iam.conformance.Value;
import dev.cloudeko.iam.conformance.condition.AnswerTotp;
import dev.cloudeko.iam.conformance.condition.Authenticate;
import dev.cloudeko.iam.conformance.condition.ExpectChallenge;
import dev.cloudeko.iam.conformance.condition.ExpectNoResult;
import dev.cloudeko.iam.conformance.condition.ExpectPrincipal;
import dev.cloudeko.iam.conformance.condition.ExpectSessionIssue;
import java.time.Duration;

@Summary("A password and a code sign in, and the password alone does not.")
final class TotpSignIn extends AccountModule {

  @Override
  protected void run() {
    prepareAnne();
    enrolTotp();
    passPasswordStage();
    callAndStopOnFailure(new ExpectNoResult(), Requirement.TOTP_SIGN_IN);
    callAndContinueOnFailure(new ExpectChallenge("cloudeko.iam.authentication.v1.TotpAnswer", true), Requirement.TOTP_SIGN_IN);
    callAndContinueOnFailure(new ExpectChallenge("cloudeko.iam.authentication.v1.PasswordAnswer", false),
        Requirement.TOTP_SIGN_IN);
    callAndStopOnFailure(new AnswerTotp(Value.TOTP_SECRET, 0), Requirement.TOTP_SIGN_IN);
    callAndStopOnFailure(new ExpectSessionIssue(), Requirement.TOTP_SIGN_IN);
    call(new Authenticate());
    callAndStopOnFailure(new ExpectPrincipal(ANNE, "accounts/anne", Duration.ofDays(30)), Requirement.TOTP_SIGN_IN);
  }
}

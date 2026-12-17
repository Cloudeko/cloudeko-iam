package dev.cloudeko.iam.conformance.password;

import static dev.cloudeko.iam.IamFixture.ANNE;

import dev.cloudeko.iam.conformance.AccountModule;
import dev.cloudeko.iam.conformance.Requirement;
import dev.cloudeko.iam.conformance.Summary;
import dev.cloudeko.iam.conformance.condition.AnswerPassword;
import dev.cloudeko.iam.conformance.condition.Authenticate;
import dev.cloudeko.iam.conformance.condition.ExpectChallenge;
import dev.cloudeko.iam.conformance.condition.ExpectPrincipal;
import dev.cloudeko.iam.conformance.condition.ExpectSessionIssue;
import dev.cloudeko.iam.conformance.condition.StartExchange;
import java.time.Duration;

@Summary("The right password issues a session of the account.")
final class PasswordSignIn extends AccountModule {

  @Override
  protected void run() {
    prepareAnne();
    call(new StartExchange("", "sign-in", EMAIL));
    callAndContinueOnFailure(new ExpectChallenge("cloudeko.iam.authentication.v1.PasswordAnswer", true),
        Requirement.PASSWORD_SIGN_IN);
    callAndStopOnFailure(new AnswerPassword(PASSWORD), Requirement.PASSWORD_SIGN_IN);
    callAndStopOnFailure(new ExpectSessionIssue(), Requirement.PASSWORD_SIGN_IN);
    call(new Authenticate());
    callAndStopOnFailure(new ExpectPrincipal(ANNE, "accounts/anne", Duration.ofDays(30)), Requirement.PASSWORD_SIGN_IN);
  }
}

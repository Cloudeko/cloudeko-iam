package dev.cloudeko.iam.conformance.provider;

import dev.cloudeko.iam.conformance.Requirement;
import dev.cloudeko.iam.conformance.Summary;
import dev.cloudeko.iam.conformance.condition.AnswerPassword;
import dev.cloudeko.iam.conformance.condition.ExpectChallenge;
import dev.cloudeko.iam.conformance.condition.ExpectPendingLink;
import dev.cloudeko.iam.conformance.condition.ExpectProviderAccount;
import dev.cloudeko.iam.conformance.condition.SignInAtProvider;
import dev.cloudeko.iam.conformance.condition.StartExchange;

@Summary("A provider account of a verified email asks for a factor of its account, then is linked.")
final class ProviderEmailConfirm extends ProviderModule {

  @Override
  protected void run() {
    prepareVerifiedAnne();
    call(new StartExchange("", "confirm-at-provider-by-email", ""));
    callAndStopOnFailure(new SignInAtProvider("oidc", EMAIL), Requirement.PROVIDER_EMAIL_CONFIRM);
    callAndStopOnFailure(new ExpectPendingLink(EMAIL), Requirement.PROVIDER_EMAIL_CONFIRM);
    callAndStopOnFailure(new ExpectChallenge("cloudeko.iam.authentication.v1.PasswordAnswer", true),
        Requirement.PROVIDER_EMAIL_CONFIRM);
    callAndStopOnFailure(new AnswerPassword(PASSWORD), Requirement.PROVIDER_EMAIL_CONFIRM);
    callAndStopOnFailure(new ExpectProviderAccount("accounts/anne"), Requirement.PROVIDER_EMAIL_CONFIRM);
    call(new StartExchange("", "sign-in-at-provider", ""));
    callAndStopOnFailure(new SignInAtProvider("oidc", EMAIL), Requirement.PROVIDER_EMAIL_CONFIRM);
    callAndStopOnFailure(new ExpectProviderAccount("accounts/anne"), Requirement.PROVIDER_EMAIL_CONFIRM);
  }
}

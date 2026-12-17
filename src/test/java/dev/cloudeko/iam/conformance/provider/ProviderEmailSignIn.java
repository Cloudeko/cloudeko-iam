package dev.cloudeko.iam.conformance.provider;

import dev.cloudeko.iam.conformance.Requirement;
import dev.cloudeko.iam.conformance.Summary;
import dev.cloudeko.iam.conformance.condition.ExpectProviderAccount;
import dev.cloudeko.iam.conformance.condition.SignInAtProvider;
import dev.cloudeko.iam.conformance.condition.StartExchange;

@Summary("A provider account of a verified email signs in to its account, which later sign-ins reach.")
final class ProviderEmailSignIn extends ProviderModule {

  @Override
  protected void run() {
    prepareVerifiedAnne();
    call(new StartExchange("", "sign-in-at-provider-by-email", ""));
    callAndStopOnFailure(new SignInAtProvider("oidc", EMAIL), Requirement.PROVIDER_EMAIL_SIGN_IN);
    callAndStopOnFailure(new ExpectProviderAccount("accounts/anne"), Requirement.PROVIDER_EMAIL_SIGN_IN);
    call(new StartExchange("", "sign-in-at-provider", ""));
    callAndStopOnFailure(new SignInAtProvider("oidc", EMAIL), Requirement.PROVIDER_EMAIL_SIGN_IN);
    callAndStopOnFailure(new ExpectProviderAccount("accounts/anne"), Requirement.PROVIDER_EMAIL_SIGN_IN);
  }
}

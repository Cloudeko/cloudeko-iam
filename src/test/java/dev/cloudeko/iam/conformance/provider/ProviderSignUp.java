package dev.cloudeko.iam.conformance.provider;

import dev.cloudeko.iam.conformance.AccountModule;
import dev.cloudeko.iam.conformance.Requirement;
import dev.cloudeko.iam.conformance.Summary;
import dev.cloudeko.iam.conformance.condition.ExpectProviderAccount;
import dev.cloudeko.iam.conformance.condition.PrepareAccounts;
import dev.cloudeko.iam.conformance.condition.SignInAtProvider;
import dev.cloudeko.iam.conformance.condition.StartExchange;

@Summary("An exchange that creates accounts creates one for an unlinked provider account, which later sign-ins reach.")
final class ProviderSignUp extends AccountModule {

  @Override
  protected void run() {
    call(new PrepareAccounts());
    call(new StartExchange("", "sign-up-at-provider", ""));
    callAndStopOnFailure(new SignInAtProvider("oidc", "alice"), Requirement.PROVIDER_SIGN_UP);
    callAndStopOnFailure(new ExpectProviderAccount(""), Requirement.PROVIDER_SIGN_UP);
    call(new StartExchange("", "sign-in-at-provider", ""));
    callAndStopOnFailure(new SignInAtProvider("oidc", "alice"), Requirement.PROVIDER_SIGN_UP);
    callAndStopOnFailure(new ExpectProviderAccount("*"), Requirement.PROVIDER_SIGN_UP);
  }
}

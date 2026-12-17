package dev.cloudeko.iam.conformance.provider;

import static dev.cloudeko.iam.IamFixture.ANNE;

import dev.cloudeko.iam.authentication.v1.Factor;
import dev.cloudeko.iam.conformance.AccountModule;
import dev.cloudeko.iam.conformance.Requirement;
import dev.cloudeko.iam.conformance.Summary;
import dev.cloudeko.iam.conformance.condition.ExpectFactorResult;
import dev.cloudeko.iam.conformance.condition.ExpectProviderAccount;
import dev.cloudeko.iam.conformance.condition.SignInAtProvider;
import dev.cloudeko.iam.conformance.condition.StartExchange;

@Summary("A signed-in account links a provider account without ID tokens, whose sign-in then reaches it.")
final class ProviderLink extends AccountModule {

  @Override
  protected void run() {
    prepareAnne();
    call(new StartExchange(ANNE, "link-provider", ""));
    callAndStopOnFailure(new SignInAtProvider("oauth", "anne-at-provider"), Requirement.PROVIDER_LINK);
    callAndStopOnFailure(new ExpectFactorResult(Factor.Kind.PROVIDER, "accounts/anne"), Requirement.PROVIDER_LINK);
    call(new StartExchange("", "sign-in-at-provider", ""));
    callAndStopOnFailure(new SignInAtProvider("oauth", "anne-at-provider"), Requirement.PROVIDER_LINK);
    callAndStopOnFailure(new ExpectProviderAccount("accounts/anne"), Requirement.PROVIDER_LINK);
  }
}

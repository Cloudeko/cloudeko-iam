package dev.cloudeko.iam.conformance.provider;

import dev.cloudeko.iam.FakeProvider;
import dev.cloudeko.iam.conformance.AccountModule;
import dev.cloudeko.iam.conformance.Requirement;
import dev.cloudeko.iam.conformance.Summary;
import dev.cloudeko.iam.conformance.condition.ExpectStatus;
import dev.cloudeko.iam.conformance.condition.PrepareAccounts;
import dev.cloudeko.iam.conformance.condition.SignInAtProvider;
import dev.cloudeko.iam.conformance.condition.StartExchange;
import io.vertx.grpc.common.GrpcStatus;

@Summary("A code made for another PKCE challenge is wrong.")
final class ProviderCodeChallenge extends AccountModule {

  @Override
  protected void run() {
    call(new PrepareAccounts());
    call(new StartExchange("", "sign-up-at-provider", ""));
    callAndStopOnFailure(new ExpectStatus(GrpcStatus.PERMISSION_DENIED, new SignInAtProvider("oidc", "alice",
        FakeProvider.Forgery.CODE_CHALLENGE)), Requirement.PROVIDER_CALLBACK);
  }
}

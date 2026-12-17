package dev.cloudeko.iam.conformance.provider;

import dev.cloudeko.iam.conformance.AccountModule;
import dev.cloudeko.iam.conformance.Requirement;
import dev.cloudeko.iam.conformance.Summary;
import dev.cloudeko.iam.conformance.condition.AnswerSpentProviderCode;
import dev.cloudeko.iam.conformance.condition.ExpectStatus;
import dev.cloudeko.iam.conformance.condition.PrepareAccounts;
import dev.cloudeko.iam.conformance.condition.SignInAtProvider;
import dev.cloudeko.iam.conformance.condition.StartExchange;
import io.vertx.grpc.common.GrpcStatus;

@Summary("A code that an exchange traded is wrong in another.")
final class ProviderCodeReplay extends AccountModule {

  @Override
  protected void run() {
    call(new PrepareAccounts());
    call(new StartExchange("", "sign-up-at-provider", ""));
    call(new SignInAtProvider("oidc", "alice"));
    call(new StartExchange("", "sign-in-at-provider", ""));
    callAndStopOnFailure(new ExpectStatus(GrpcStatus.PERMISSION_DENIED, new AnswerSpentProviderCode("oidc")),
        Requirement.PROVIDER_CALLBACK);
  }
}

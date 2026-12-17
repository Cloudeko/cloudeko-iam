package dev.cloudeko.iam.conformance.provider;

import dev.cloudeko.iam.conformance.Requirement;
import dev.cloudeko.iam.conformance.Summary;
import dev.cloudeko.iam.conformance.condition.ExpectStatus;
import dev.cloudeko.iam.conformance.condition.SignInAtProvider;
import dev.cloudeko.iam.conformance.condition.StartExchange;
import io.vertx.grpc.common.GrpcStatus;

@Summary("An email that Iam did not verify reaches no account.")
final class ProviderEmailOfUnverifiedIdentifier extends ProviderModule {

  @Override
  protected void run() {
    prepareAnne();
    call(new StartExchange("", "sign-in-at-provider-by-email", ""));
    callAndStopOnFailure(new ExpectStatus(GrpcStatus.FAILED_PRECONDITION, new SignInAtProvider("oidc", EMAIL)),
        Requirement.PROVIDER_EMAIL_VERIFIED);
  }
}

package dev.cloudeko.iam.conformance.provider;

import static dev.cloudeko.iam.IamFixture.ANNE;
import static dev.cloudeko.iam.IamFixture.BOB;

import dev.cloudeko.iam.conformance.AccountModule;
import dev.cloudeko.iam.conformance.Requirement;
import dev.cloudeko.iam.conformance.Summary;
import dev.cloudeko.iam.conformance.condition.CreateAccount;
import dev.cloudeko.iam.conformance.condition.ExpectStatus;
import dev.cloudeko.iam.conformance.condition.SignInAtProvider;
import dev.cloudeko.iam.conformance.condition.StartExchange;
import io.vertx.grpc.common.GrpcStatus;

@Summary("A provider account that one account links is not linked to another.")
final class ProviderLinkUniqueness extends AccountModule {

  @Override
  protected void run() {
    prepareAnne();
    call(new CreateAccount("bob", "bob@acme.dev", PASSWORD));
    call(new StartExchange(ANNE, "link-provider", ""));
    call(new SignInAtProvider("oauth", "shared"));
    call(new StartExchange(BOB, "link-provider", ""));
    callAndStopOnFailure(new ExpectStatus(GrpcStatus.ALREADY_EXISTS, new SignInAtProvider("oauth", "shared")),
        Requirement.PROVIDER_LINK_UNIQUE);
  }
}

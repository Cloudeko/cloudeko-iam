package dev.cloudeko.iam.conformance.provider;

import static dev.cloudeko.iam.IamFixture.ANNE;
import static dev.cloudeko.iam.IamFixture.BOB;

import dev.cloudeko.iam.authentication.v1.Factor;
import dev.cloudeko.iam.conformance.Requirement;
import dev.cloudeko.iam.conformance.Summary;
import dev.cloudeko.iam.conformance.condition.CreateAccount;
import dev.cloudeko.iam.conformance.condition.DeleteFactor;
import dev.cloudeko.iam.conformance.condition.ExpectFactorResult;
import dev.cloudeko.iam.conformance.condition.ExpectStatus;
import dev.cloudeko.iam.conformance.condition.SignInAtProvider;
import dev.cloudeko.iam.conformance.condition.StartExchange;
import io.vertx.grpc.common.GrpcStatus;

@Summary("A removed provider account signs nobody in, and another account can link it.")
final class ProviderUnlink extends ProviderModule {

  @Override
  protected void run() {
    prepareAnne();
    call(new CreateAccount("bob", "bob@acme.dev", PASSWORD));
    call(new StartExchange(ANNE, "link-provider", ""));
    call(new SignInAtProvider("oauth", "shared"));
    callAndStopOnFailure(new DeleteFactor("accounts/anne", ANNE, Factor.Kind.PROVIDER), Requirement.FACTOR_DELETE);
    call(new StartExchange("", "sign-in-at-provider", ""));
    callAndStopOnFailure(new ExpectStatus(GrpcStatus.FAILED_PRECONDITION, new SignInAtProvider("oauth", "shared")),
        Requirement.FACTOR_DELETE);
    call(new StartExchange(BOB, "link-provider", ""));
    callAndStopOnFailure(new SignInAtProvider("oauth", "shared"), Requirement.FACTOR_DELETE);
    callAndStopOnFailure(new ExpectFactorResult(Factor.Kind.PROVIDER, "accounts/bob"), Requirement.FACTOR_DELETE);
  }
}

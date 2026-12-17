package dev.cloudeko.iam.conformance.provider;

import static dev.cloudeko.iam.IamFixture.ANNE;
import static dev.cloudeko.iam.IamFixture.BOB;

import dev.cloudeko.iam.authentication.v1.Factor;
import dev.cloudeko.iam.conformance.Requirement;
import dev.cloudeko.iam.conformance.Summary;
import dev.cloudeko.iam.conformance.condition.DeleteFactor;
import dev.cloudeko.iam.conformance.condition.ExpectStatus;
import dev.cloudeko.iam.conformance.condition.SignInAtProvider;
import dev.cloudeko.iam.conformance.condition.StartExchange;
import io.vertx.grpc.common.GrpcStatus;

@Summary("Only its account removes a factor.")
final class FactorDeletePermission extends ProviderModule {

  @Override
  protected void run() {
    prepareAnne();
    call(new StartExchange(ANNE, "link-provider", ""));
    call(new SignInAtProvider("oauth", "anne-at-provider"));
    callAndStopOnFailure(
        new ExpectStatus(GrpcStatus.PERMISSION_DENIED, new DeleteFactor("accounts/anne", BOB, Factor.Kind.PROVIDER)),
        Requirement.FACTOR_DELETE);
  }
}

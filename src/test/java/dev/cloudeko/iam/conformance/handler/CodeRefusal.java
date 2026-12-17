package dev.cloudeko.iam.conformance.handler;

import static dev.cloudeko.iam.IamFixture.ANNE;

import dev.cloudeko.iam.conformance.AccountModule;
import dev.cloudeko.iam.conformance.Requirement;
import dev.cloudeko.iam.conformance.Summary;
import dev.cloudeko.iam.conformance.condition.AddCodeRefusal;
import dev.cloudeko.iam.conformance.condition.ExpectStatus;
import dev.cloudeko.iam.conformance.condition.StartExchange;
import io.vertx.grpc.common.GrpcStatus;

@Summary("An interceptor that cannot send a code stops the exchange.")
final class CodeRefusal extends AccountModule {

  @Override
  protected void run() {
    prepareAnne();
    call(new AddCodeRefusal(GrpcStatus.UNAVAILABLE));
    callAndStopOnFailure(new ExpectStatus(GrpcStatus.UNAVAILABLE, new StartExchange(ANNE, "verify", EMAIL)),
        Requirement.HANDLER_CODE);
  }
}

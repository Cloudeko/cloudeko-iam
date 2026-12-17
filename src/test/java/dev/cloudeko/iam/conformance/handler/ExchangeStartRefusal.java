package dev.cloudeko.iam.conformance.handler;

import dev.cloudeko.iam.conformance.AccountModule;
import dev.cloudeko.iam.conformance.Requirement;
import dev.cloudeko.iam.conformance.Summary;
import dev.cloudeko.iam.conformance.condition.AddRefusal;
import dev.cloudeko.iam.conformance.condition.ExpectStatus;
import dev.cloudeko.iam.conformance.condition.Moment;
import dev.cloudeko.iam.conformance.condition.StartExchange;
import io.vertx.grpc.common.GrpcStatus;

@Summary("An interceptor of the start can refuse an exchange.")
final class ExchangeStartRefusal extends AccountModule {

  @Override
  protected void run() {
    prepareAnne();
    call(new AddRefusal(Moment.START, GrpcStatus.PERMISSION_DENIED));
    callAndStopOnFailure(new ExpectStatus(GrpcStatus.PERMISSION_DENIED, new StartExchange("", "sign-in", EMAIL)),
        Requirement.HANDLER_EXCHANGE_START);
  }
}

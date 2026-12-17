package dev.cloudeko.iam.conformance.exchange;

import dev.cloudeko.iam.conformance.AccountModule;
import dev.cloudeko.iam.conformance.Requirement;
import dev.cloudeko.iam.conformance.Summary;
import dev.cloudeko.iam.conformance.condition.AnswerPassword;
import dev.cloudeko.iam.conformance.condition.ExpectStatus;
import dev.cloudeko.iam.conformance.condition.MakeExchangeOlder;
import dev.cloudeko.iam.conformance.condition.StartExchange;
import io.vertx.grpc.common.GrpcStatus;
import java.time.Duration;

@Summary("An expired exchange takes no answer, not even the right one.")
final class ExchangeExpiry extends AccountModule {

  @Override
  protected void run() {
    prepareAnne();
    call(new StartExchange("", "sign-in", EMAIL));
    call(new MakeExchangeOlder(Duration.ofMinutes(16)));
    callAndStopOnFailure(new ExpectStatus(GrpcStatus.FAILED_PRECONDITION, new AnswerPassword(PASSWORD)),
        Requirement.EXCHANGE_EXPIRY);
  }
}

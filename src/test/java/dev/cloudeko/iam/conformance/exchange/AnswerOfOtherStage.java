package dev.cloudeko.iam.conformance.exchange;

import com.google.protobuf.Any;
import com.google.protobuf.StringValue;
import dev.cloudeko.iam.conformance.AccountModule;
import dev.cloudeko.iam.conformance.Requirement;
import dev.cloudeko.iam.conformance.Summary;
import dev.cloudeko.iam.conformance.condition.AnswerAny;
import dev.cloudeko.iam.conformance.condition.AnswerCodeText;
import dev.cloudeko.iam.conformance.condition.ExpectStatus;
import dev.cloudeko.iam.conformance.condition.StartExchange;
import io.vertx.grpc.common.GrpcStatus;

@Summary("An answer that the stage does not take is refused.")
final class AnswerOfOtherStage extends AccountModule {

  @Override
  protected void run() {
    prepareAnne();
    call(new StartExchange("", "sign-in", EMAIL));
    callAndContinueOnFailure(new ExpectStatus(GrpcStatus.INVALID_ARGUMENT, new AnswerCodeText("123456")),
        Requirement.EXCHANGE_ANSWER);
    callAndContinueOnFailure(new ExpectStatus(GrpcStatus.INVALID_ARGUMENT, new AnswerAny("a StringValue",
        Any.pack(StringValue.of(PASSWORD)))), Requirement.EXCHANGE_ANSWER);
  }
}

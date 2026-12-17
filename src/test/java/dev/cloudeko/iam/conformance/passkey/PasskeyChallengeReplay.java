package dev.cloudeko.iam.conformance.passkey;

import dev.cloudeko.iam.conformance.Requirement;
import dev.cloudeko.iam.conformance.Summary;
import dev.cloudeko.iam.conformance.Value;
import dev.cloudeko.iam.conformance.condition.AnswerPasskeyRequest;
import dev.cloudeko.iam.conformance.condition.ExpectStatus;
import dev.cloudeko.iam.conformance.condition.KeepExchange;
import dev.cloudeko.iam.conformance.condition.StartExchange;
import io.vertx.grpc.common.GrpcStatus;

@Summary("An answer to the challenge of another exchange is wrong.")
final class PasskeyChallengeReplay extends PasskeyModule {

  @Override
  protected void run() {
    prepareAnne();
    enrolPasskey();
    call(new StartExchange("", "sign-in", EMAIL));
    call(new KeepExchange(Value.OTHER_EXCHANGE));
    call(new StartExchange("", "sign-in", EMAIL));
    callAndStopOnFailure(new ExpectStatus(GrpcStatus.PERMISSION_DENIED, new AnswerPasskeyRequest(Value.OTHER_EXCHANGE)),
        Requirement.PASSKEY_CHALLENGE);
  }
}

package dev.cloudeko.iam.conformance.passkey;

import dev.cloudeko.iam.conformance.Requirement;
import dev.cloudeko.iam.conformance.Summary;
import dev.cloudeko.iam.conformance.condition.AnswerPasskeyRequest;
import dev.cloudeko.iam.conformance.condition.AnswerPassword;
import dev.cloudeko.iam.conformance.condition.ExpectSessionIssue;
import dev.cloudeko.iam.conformance.condition.ExpectStatus;
import dev.cloudeko.iam.conformance.condition.StartExchange;
import io.vertx.grpc.common.GrpcStatus;

@Summary("A phishing-resistant stage takes a passkey, and no password.")
final class PhishingResistance extends PasskeyModule {

  @Override
  protected void run() {
    prepareAnne();
    enrolPasskey();
    call(new StartExchange("", "sign-in-with-passkey", EMAIL));
    callAndContinueOnFailure(new ExpectStatus(GrpcStatus.INVALID_ARGUMENT, new AnswerPassword(PASSWORD)),
        Requirement.PHISHING_RESISTANCE);
    callAndStopOnFailure(new AnswerPasskeyRequest(), Requirement.PHISHING_RESISTANCE);
    callAndStopOnFailure(new ExpectSessionIssue(), Requirement.PHISHING_RESISTANCE);
  }
}

package dev.cloudeko.iam.conformance.password;

import dev.cloudeko.iam.conformance.AccountModule;
import dev.cloudeko.iam.conformance.Requirement;
import dev.cloudeko.iam.conformance.Summary;
import dev.cloudeko.iam.conformance.Value;
import dev.cloudeko.iam.conformance.condition.AnswerPassword;
import dev.cloudeko.iam.conformance.condition.ExpectNoDelivery;
import dev.cloudeko.iam.conformance.condition.ExpectSameChallenges;
import dev.cloudeko.iam.conformance.condition.ExpectStatus;
import dev.cloudeko.iam.conformance.condition.KeepExchange;
import dev.cloudeko.iam.conformance.condition.StartExchange;
import io.vertx.grpc.common.GrpcStatus;

@Summary("An unknown address takes the same answers, none of them right, and exhausts the same way.")
final class UnknownAddress extends AccountModule {

  @Override
  protected void run() {
    prepareAnne();
    call(new StartExchange("", "sign-in", EMAIL));
    call(new KeepExchange(Value.OTHER_EXCHANGE));
    call(new StartExchange("", "sign-in", "nobody@acme.dev"));
    callAndContinueOnFailure(new ExpectSameChallenges(Value.OTHER_EXCHANGE), Requirement.PASSWORD_ENUMERATION);
    callAndContinueOnFailure(new ExpectNoDelivery(), Requirement.PASSWORD_ENUMERATION);
    for (int attempt = 0; attempt < 3; attempt++) {
      callAndStopOnFailure(new ExpectStatus(GrpcStatus.PERMISSION_DENIED, new AnswerPassword(PASSWORD)),
          Requirement.PASSWORD_ENUMERATION);
    }
    callAndStopOnFailure(new ExpectStatus(GrpcStatus.RESOURCE_EXHAUSTED, new AnswerPassword(PASSWORD)),
        Requirement.PASSWORD_ENUMERATION);
  }
}

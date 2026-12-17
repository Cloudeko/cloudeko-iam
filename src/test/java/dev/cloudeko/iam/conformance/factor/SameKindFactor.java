package dev.cloudeko.iam.conformance.factor;

import dev.cloudeko.iam.conformance.AccountModule;
import dev.cloudeko.iam.conformance.Requirement;
import dev.cloudeko.iam.conformance.Summary;
import dev.cloudeko.iam.conformance.condition.AnswerPassword;
import dev.cloudeko.iam.conformance.condition.ExpectStatus;
import io.vertx.grpc.common.GrpcStatus;

@Summary("Two answers of the same kind are not two factors.")
final class SameKindFactor extends AccountModule {

  @Override
  protected void run() {
    prepareAnne();
    passPasswordStage();
    callAndStopOnFailure(new ExpectStatus(GrpcStatus.INVALID_ARGUMENT, new AnswerPassword(PASSWORD)),
        Requirement.FACTOR_KIND);
  }
}

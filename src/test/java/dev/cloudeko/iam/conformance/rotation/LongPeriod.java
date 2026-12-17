package dev.cloudeko.iam.conformance.rotation;

import dev.cloudeko.iam.conformance.KeyModule;
import dev.cloudeko.iam.conformance.Requirement;
import dev.cloudeko.iam.conformance.Summary;
import dev.cloudeko.iam.conformance.condition.CreateKeyWithExactPeriod;
import dev.cloudeko.iam.conformance.condition.ExpectStatus;
import io.vertx.grpc.common.GrpcStatus;
import java.time.Duration;

@Summary("A rotation period is at most 50 years.")
final class LongPeriod extends KeyModule {

  @Override
  protected void run() {
    preparePayments();
    callAndContinueOnFailure(new ExpectStatus(GrpcStatus.INVALID_ARGUMENT, new CreateKeyWithExactPeriod(
        "acme.dev/Organization:organizations/acme", "eternal", Duration.ofDays(18_263))), Requirement.KEY_PERIOD);
    callAndContinueOnFailure(
        new CreateKeyWithExactPeriod("acme.dev/Organization:organizations/acme", "patient", Duration.ofDays(18_262)),
        Requirement.KEY_PERIOD);
  }
}

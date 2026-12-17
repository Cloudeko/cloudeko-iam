package dev.cloudeko.iam.conformance.encryption;

import dev.cloudeko.iam.conformance.KeyModule;
import dev.cloudeko.iam.conformance.Requirement;
import dev.cloudeko.iam.conformance.Summary;
import dev.cloudeko.iam.conformance.condition.CreateKey;
import dev.cloudeko.iam.conformance.condition.ExpectStatus;
import dev.cloudeko.iam.crypto.v1.Algorithm;
import io.vertx.grpc.common.GrpcStatus;
import java.time.Duration;

@Summary("A rotation period is not negative.")
final class NegativePeriod extends KeyModule {

  @Override
  protected void run() {
    preparePayments();
    callAndStopOnFailure(
        new ExpectStatus(GrpcStatus.INVALID_ARGUMENT,
            new CreateKey("acme.dev/Organization:organizations/acme", "invalid", Algorithm.AES256_GCM,
                Duration.ofSeconds(-1))),
        Requirement.KEY_CREATE);
  }
}

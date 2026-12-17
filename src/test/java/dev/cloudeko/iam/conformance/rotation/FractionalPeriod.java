package dev.cloudeko.iam.conformance.rotation;

import static dev.cloudeko.iam.IamFixture.ANNE;

import dev.cloudeko.iam.conformance.KeyModule;
import dev.cloudeko.iam.conformance.Requirement;
import dev.cloudeko.iam.conformance.Summary;
import dev.cloudeko.iam.conformance.Value;
import dev.cloudeko.iam.conformance.condition.CreateKeyWithExactPeriod;
import dev.cloudeko.iam.conformance.condition.ExpectStatus;
import dev.cloudeko.iam.conformance.condition.GetKey;
import dev.cloudeko.iam.conformance.condition.UpdateKeyWithExactPeriod;
import io.vertx.grpc.common.GrpcStatus;
import java.time.Duration;

@Summary("A rotation period is a whole number of seconds, when a key is created and when it changes.")
final class FractionalPeriod extends KeyModule {

  @Override
  protected void run() {
    preparePayments();
    callAndContinueOnFailure(new ExpectStatus(GrpcStatus.INVALID_ARGUMENT, new CreateKeyWithExactPeriod(
        "acme.dev/Organization:organizations/acme", "fraction", Duration.ofSeconds(90, 500_000_000))), Requirement.KEY_PERIOD);
    call(new GetKey(ANNE, "keys/payments", Value.KEY_BEFORE));
    callAndContinueOnFailure(new ExpectStatus(GrpcStatus.INVALID_ARGUMENT, new UpdateKeyWithExactPeriod(
        Value.KEY_BEFORE, Duration.ofSeconds(3600, 1))), Requirement.KEY_PERIOD);
  }
}

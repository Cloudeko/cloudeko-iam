package dev.cloudeko.iam.conformance.rotation;

import static dev.cloudeko.iam.IamFixture.ANNE;

import dev.cloudeko.iam.conformance.KeyModule;
import dev.cloudeko.iam.conformance.Requirement;
import dev.cloudeko.iam.conformance.Summary;
import dev.cloudeko.iam.conformance.Value;
import dev.cloudeko.iam.conformance.condition.CreateKeyWithExactPeriod;
import dev.cloudeko.iam.conformance.condition.ExpectNextRotation;
import dev.cloudeko.iam.conformance.condition.ExpectStatus;
import dev.cloudeko.iam.conformance.condition.GetKey;
import dev.cloudeko.iam.conformance.condition.UpdateKeyWithExactPeriod;
import io.vertx.grpc.common.GrpcStatus;
import java.time.Duration;

@Summary("A rotation period other than zero is at least a minute, when a key is created and when it changes.")
final class ShortPeriod extends KeyModule {

  @Override
  protected void run() {
    preparePayments();
    callAndContinueOnFailure(new ExpectStatus(GrpcStatus.INVALID_ARGUMENT, new CreateKeyWithExactPeriod(
        "acme.dev/Organization:organizations/acme", "hasty", Duration.ofSeconds(59))), Requirement.KEY_PERIOD);
    callAndContinueOnFailure(new ExpectStatus(GrpcStatus.INVALID_ARGUMENT, new CreateKeyWithExactPeriod(
        "acme.dev/Organization:organizations/acme", "instant", Duration.ofMillis(500))), Requirement.KEY_PERIOD);
    callAndStopOnFailure(
        new CreateKeyWithExactPeriod("acme.dev/Organization:organizations/acme", "brisk", Duration.ofMinutes(1)),
        Requirement.KEY_PERIOD);
    callAndContinueOnFailure(new ExpectNextRotation(Duration.ofMinutes(1)), Requirement.KEY_PERIOD);
    call(new GetKey(ANNE, "keys/payments", Value.KEY_BEFORE));
    callAndContinueOnFailure(new ExpectStatus(GrpcStatus.INVALID_ARGUMENT, new UpdateKeyWithExactPeriod(
        Value.KEY_BEFORE, Duration.ofSeconds(30))), Requirement.KEY_PERIOD);
  }
}

package dev.cloudeko.iam.conformance.encryption;

import dev.cloudeko.iam.conformance.KeyModule;
import dev.cloudeko.iam.conformance.Requirement;
import dev.cloudeko.iam.conformance.Summary;
import dev.cloudeko.iam.conformance.condition.CreateKey;
import dev.cloudeko.iam.conformance.condition.ExpectStatus;
import dev.cloudeko.iam.crypto.v1.Algorithm;
import io.vertx.grpc.common.GrpcStatus;

@Summary("A key names its algorithm, which decides its purpose.")
final class KeyAlgorithm extends KeyModule {

  @Override
  protected void run() {
    preparePayments();
    callAndStopOnFailure(
        new ExpectStatus(GrpcStatus.INVALID_ARGUMENT, new CreateKey("acme.dev/Organization:organizations/acme", "invalid",
            Algorithm.ALGORITHM_UNSPECIFIED)),
        Requirement.KEY_CREATE);
  }
}

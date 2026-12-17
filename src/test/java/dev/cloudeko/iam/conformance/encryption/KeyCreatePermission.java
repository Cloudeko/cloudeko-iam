package dev.cloudeko.iam.conformance.encryption;

import static dev.cloudeko.iam.IamFixture.BOB;

import dev.cloudeko.iam.conformance.KeyModule;
import dev.cloudeko.iam.conformance.Requirement;
import dev.cloudeko.iam.conformance.Summary;
import dev.cloudeko.iam.conformance.condition.CreateKey;
import dev.cloudeko.iam.conformance.condition.ExpectStatus;
import dev.cloudeko.iam.crypto.v1.Algorithm;
import io.vertx.grpc.common.GrpcStatus;
import java.time.Duration;

@Summary("Creating a key needs the create permission on its parent.")
final class KeyCreatePermission extends KeyModule {

  @Override
  protected void run() {
    preparePayments();
    callAndStopOnFailure(
        new ExpectStatus(GrpcStatus.PERMISSION_DENIED,
            new CreateKey(BOB, "acme.dev/Organization:organizations/acme", "mine", Algorithm.AES256_GCM,
                Duration.ZERO)),
        Requirement.KEY_CREATE);
  }
}

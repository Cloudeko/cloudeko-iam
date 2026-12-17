package dev.cloudeko.iam.conformance.rotation;

import static dev.cloudeko.iam.IamFixture.ANNE;
import static dev.cloudeko.iam.IamFixture.BOB;

import dev.cloudeko.iam.conformance.KeyModule;
import dev.cloudeko.iam.conformance.Requirement;
import dev.cloudeko.iam.conformance.Summary;
import dev.cloudeko.iam.conformance.condition.ExpectStatus;
import dev.cloudeko.iam.conformance.condition.GrantRelation;
import dev.cloudeko.iam.conformance.condition.RotateKey;
import io.vertx.grpc.common.GrpcStatus;

@Summary("A rotation needs the admin relation on the key.")
final class RotationPermission extends KeyModule {

  @Override
  protected void run() {
    preparePayments();
    call(new GrantRelation(ANNE, "iam.cloudeko.dev/Key:keys/payments", "encrypter", BOB));
    callAndStopOnFailure(new ExpectStatus(GrpcStatus.PERMISSION_DENIED, new RotateKey(BOB, "keys/payments")),
        Requirement.KEY_PERMISSION);
  }
}

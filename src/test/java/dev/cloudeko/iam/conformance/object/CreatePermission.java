package dev.cloudeko.iam.conformance.object;

import static dev.cloudeko.iam.IamFixture.ANNE;
import static dev.cloudeko.iam.IamFixture.BOB;

import dev.cloudeko.iam.conformance.AccessModule;
import dev.cloudeko.iam.conformance.Requirement;
import dev.cloudeko.iam.conformance.Summary;
import dev.cloudeko.iam.conformance.condition.CreateObject;
import dev.cloudeko.iam.conformance.condition.ExpectStatus;
import io.vertx.grpc.common.GrpcStatus;

@Summary("Creating under a parent needs the type's create permission on it.")
final class CreatePermission extends AccessModule {

  @Override
  protected void run() {
    call(new CreateObject(ANNE, "acme.dev/Organization:organizations/acme", ""));
    callAndStopOnFailure(
        new ExpectStatus(GrpcStatus.PERMISSION_DENIED,
            new CreateObject(BOB, "acme.dev/Project:projects/ledger", "acme.dev/Organization:organizations/acme")),
        Requirement.OBJECT_PERMISSION);
  }
}

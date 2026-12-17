package dev.cloudeko.iam.conformance.object;

import static dev.cloudeko.iam.IamFixture.ANNE;

import dev.cloudeko.iam.conformance.AccessModule;
import dev.cloudeko.iam.conformance.Requirement;
import dev.cloudeko.iam.conformance.Summary;
import dev.cloudeko.iam.conformance.condition.CreateObject;
import dev.cloudeko.iam.conformance.condition.DeleteObject;
import dev.cloudeko.iam.conformance.condition.ExpectStatus;
import io.vertx.grpc.common.GrpcStatus;

@Summary("An unknown resource is not found.")
final class UnknownObject extends AccessModule {

  @Override
  protected void run() {
    call(new CreateObject(ANNE, "acme.dev/Organization:organizations/acme", ""));
    callAndStopOnFailure(new ExpectStatus(GrpcStatus.NOT_FOUND, new DeleteObject(ANNE, "acme.dev/Project:projects/missing")),
        Requirement.OBJECT_MISSING);
  }
}

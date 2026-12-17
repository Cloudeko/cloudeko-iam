package dev.cloudeko.iam.conformance.object;

import static dev.cloudeko.iam.IamFixture.ANNE;

import dev.cloudeko.iam.conformance.AccessModule;
import dev.cloudeko.iam.conformance.Requirement;
import dev.cloudeko.iam.conformance.Summary;
import dev.cloudeko.iam.conformance.condition.CreateObject;
import dev.cloudeko.iam.conformance.condition.ExpectStatus;
import dev.cloudeko.iam.conformance.condition.ListObjects;
import io.vertx.grpc.common.GrpcStatus;

@Summary("A permission is a relation of the type.")
final class ObjectListPermission extends AccessModule {

  @Override
  protected void run() {
    call(new CreateObject(ANNE, "acme.dev/Organization:organizations/acme", ""));
    callAndStopOnFailure(new ExpectStatus(GrpcStatus.INVALID_ARGUMENT, new ListObjects(ANNE, "acme.dev/Project", "can_fly")),
        Requirement.OBJECT_LIST);
  }
}

package dev.cloudeko.iam.conformance.object;

import static dev.cloudeko.iam.IamFixture.ANNE;

import dev.cloudeko.iam.conformance.AccessModule;
import dev.cloudeko.iam.conformance.Requirement;
import dev.cloudeko.iam.conformance.Summary;
import dev.cloudeko.iam.conformance.condition.DeleteObject;
import dev.cloudeko.iam.conformance.condition.ExpectStatus;
import io.vertx.grpc.common.GrpcStatus;

@Summary("A resource with resources under it is not forgotten.")
final class ObjectWithChildren extends AccessModule {

  @Override
  protected void run() {
    prepareLedger();
    callAndStopOnFailure(
        new ExpectStatus(GrpcStatus.FAILED_PRECONDITION, new DeleteObject(ANNE, "acme.dev/Organization:organizations/acme")),
        Requirement.OBJECT_DELETE);
    callAndStopOnFailure(new DeleteObject(ANNE, "acme.dev/Project:projects/ledger"), Requirement.OBJECT_DELETE);
    callAndStopOnFailure(new DeleteObject(ANNE, "acme.dev/Organization:organizations/acme"), Requirement.OBJECT_DELETE);
  }
}

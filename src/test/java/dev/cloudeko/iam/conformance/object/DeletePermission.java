package dev.cloudeko.iam.conformance.object;

import static dev.cloudeko.iam.IamFixture.ANNE;
import static dev.cloudeko.iam.IamFixture.BOB;

import dev.cloudeko.iam.conformance.AccessModule;
import dev.cloudeko.iam.conformance.Requirement;
import dev.cloudeko.iam.conformance.Summary;
import dev.cloudeko.iam.conformance.condition.Check;
import dev.cloudeko.iam.conformance.condition.DeleteObject;
import dev.cloudeko.iam.conformance.condition.ExpectCheckAnswer;
import dev.cloudeko.iam.conformance.condition.ExpectStatus;
import dev.cloudeko.iam.conformance.condition.GrantRelation;
import io.vertx.grpc.common.GrpcStatus;

@Summary("Forgetting a resource needs the type's grant permission on it.")
final class DeletePermission extends AccessModule {

  @Override
  protected void run() {
    prepareLedger();
    call(new GrantRelation(ANNE, "acme.dev/Project:projects/ledger", "editor", BOB));
    callAndStopOnFailure(
        new ExpectStatus(GrpcStatus.PERMISSION_DENIED, new DeleteObject(BOB, "acme.dev/Project:projects/ledger")),
        Requirement.OBJECT_DELETE);
    call(new Check(BOB, "acme.dev/Project:projects/ledger", "editor"));
    callAndStopOnFailure(new ExpectCheckAnswer(true), Requirement.OBJECT_DELETE);
  }
}

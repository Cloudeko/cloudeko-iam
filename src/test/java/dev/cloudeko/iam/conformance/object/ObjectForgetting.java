package dev.cloudeko.iam.conformance.object;

import static dev.cloudeko.iam.IamFixture.ANNE;
import static dev.cloudeko.iam.IamFixture.BOB;

import dev.cloudeko.iam.conformance.AccessModule;
import dev.cloudeko.iam.conformance.Requirement;
import dev.cloudeko.iam.conformance.Summary;
import dev.cloudeko.iam.conformance.condition.Check;
import dev.cloudeko.iam.conformance.condition.CreateObject;
import dev.cloudeko.iam.conformance.condition.DeleteObject;
import dev.cloudeko.iam.conformance.condition.ExpectCheckAnswer;
import dev.cloudeko.iam.conformance.condition.ExpectStatus;
import dev.cloudeko.iam.conformance.condition.GrantRelation;
import io.vertx.grpc.common.GrpcStatus;

@Summary("A forgotten resource keeps no grant, and its name can be made known again.")
final class ObjectForgetting extends AccessModule {

  @Override
  protected void run() {
    prepareLedger();
    call(new GrantRelation(ANNE, "acme.dev/Project:projects/ledger", "viewer", BOB));
    callAndStopOnFailure(new DeleteObject(ANNE, "acme.dev/Project:projects/ledger"), Requirement.OBJECT_DELETE);
    callAndContinueOnFailure(
        new ExpectStatus(GrpcStatus.NOT_FOUND, new Check(BOB, "acme.dev/Project:projects/ledger", "can_view")),
        Requirement.OBJECT_DELETE);
    callAndStopOnFailure(new CreateObject(ANNE, "acme.dev/Project:projects/ledger", "acme.dev/Organization:organizations/acme"),
        Requirement.OBJECT_DELETE);
    call(new Check(BOB, "acme.dev/Project:projects/ledger", "can_view"));
    callAndContinueOnFailure(new ExpectCheckAnswer(false), Requirement.OBJECT_DELETE);
  }
}

package dev.cloudeko.iam.conformance.check;

import static dev.cloudeko.iam.IamFixture.ANNE;
import static dev.cloudeko.iam.IamFixture.BOB;

import dev.cloudeko.iam.conformance.AccessModule;
import dev.cloudeko.iam.conformance.Requirement;
import dev.cloudeko.iam.conformance.Summary;
import dev.cloudeko.iam.conformance.condition.Check;
import dev.cloudeko.iam.conformance.condition.ExpectStatus;
import io.vertx.grpc.common.GrpcStatus;

@Summary("A check names a relation of the type.")
final class CheckRelation extends AccessModule {

  @Override
  protected void run() {
    prepareLedger();
    callAndStopOnFailure(
        new ExpectStatus(GrpcStatus.INVALID_ARGUMENT, new Check(ANNE, BOB, "acme.dev/Project:projects/ledger", "flies")),
        Requirement.ACCESS_CHECK);
  }
}

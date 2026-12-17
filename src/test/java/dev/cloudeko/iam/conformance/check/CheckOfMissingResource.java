package dev.cloudeko.iam.conformance.check;

import static dev.cloudeko.iam.IamFixture.ANNE;

import dev.cloudeko.iam.conformance.AccessModule;
import dev.cloudeko.iam.conformance.Requirement;
import dev.cloudeko.iam.conformance.Summary;
import dev.cloudeko.iam.conformance.condition.Check;
import dev.cloudeko.iam.conformance.condition.ExpectStatus;
import io.vertx.grpc.common.GrpcStatus;

@Summary("A check on a missing resource is not found.")
final class CheckOfMissingResource extends AccessModule {

  @Override
  protected void run() {
    prepareLedger();
    callAndStopOnFailure(
        new ExpectStatus(GrpcStatus.NOT_FOUND, new Check(ANNE, "acme.dev/Project:projects/payroll", "can_view")),
        Requirement.OBJECT_MISSING);
  }
}

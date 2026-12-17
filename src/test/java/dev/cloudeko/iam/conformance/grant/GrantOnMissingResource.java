package dev.cloudeko.iam.conformance.grant;

import static dev.cloudeko.iam.IamFixture.ANNE;
import static dev.cloudeko.iam.IamFixture.BOB;

import dev.cloudeko.iam.conformance.AccessModule;
import dev.cloudeko.iam.conformance.Requirement;
import dev.cloudeko.iam.conformance.Summary;
import dev.cloudeko.iam.conformance.condition.ExpectStatus;
import dev.cloudeko.iam.conformance.condition.GrantRelation;
import io.vertx.grpc.common.GrpcStatus;

@Summary("A grant on a missing resource is not found.")
final class GrantOnMissingResource extends AccessModule {

  @Override
  protected void run() {
    prepareGroups();
    callAndStopOnFailure(
        new ExpectStatus(GrpcStatus.NOT_FOUND, new GrantRelation(ANNE, "acme.dev/Project:projects/payroll", "viewer", BOB)),
        Requirement.OBJECT_MISSING);
  }
}

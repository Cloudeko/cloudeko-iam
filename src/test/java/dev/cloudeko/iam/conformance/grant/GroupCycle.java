package dev.cloudeko.iam.conformance.grant;

import static dev.cloudeko.iam.IamFixture.ANNE;

import dev.cloudeko.iam.conformance.AccessModule;
import dev.cloudeko.iam.conformance.Requirement;
import dev.cloudeko.iam.conformance.Summary;
import dev.cloudeko.iam.conformance.condition.ExpectStatus;
import dev.cloudeko.iam.conformance.condition.GrantRelation;
import io.vertx.grpc.common.GrpcStatus;

@Summary("A grant that makes a cycle of groups is refused.")
final class GroupCycle extends AccessModule {

  @Override
  protected void run() {
    prepareGroups();
    call(new GrantRelation(ANNE, "acme.dev/Group:groups/finance", "member", "acme.dev/Group:groups/audit#member"));
    callAndContinueOnFailure(
        new ExpectStatus(GrpcStatus.FAILED_PRECONDITION, new GrantRelation(ANNE, "acme.dev/Group:groups/audit", "member",
            "acme.dev/Group:groups/finance#member")),
        Requirement.GRANT_CYCLE);
    callAndContinueOnFailure(
        new ExpectStatus(GrpcStatus.FAILED_PRECONDITION, new GrantRelation(ANNE, "acme.dev/Group:groups/finance", "member",
            "acme.dev/Group:groups/finance#member")),
        Requirement.GRANT_CYCLE);
  }
}

package dev.cloudeko.iam.conformance.list;

import static dev.cloudeko.iam.IamFixture.ANNE;
import static dev.cloudeko.iam.IamFixture.BOB;

import dev.cloudeko.iam.conformance.AccessModule;
import dev.cloudeko.iam.conformance.Requirement;
import dev.cloudeko.iam.conformance.Summary;
import dev.cloudeko.iam.conformance.condition.ExpectStatus;
import dev.cloudeko.iam.conformance.condition.GrantRelation;
import dev.cloudeko.iam.conformance.condition.ListGrants;
import io.vertx.grpc.common.GrpcStatus;

@Summary("Listing grants needs the grant permission, even for a grantee.")
final class GrantListPermission extends AccessModule {

  @Override
  protected void run() {
    prepareGroups();
    call(new GrantRelation(ANNE, "acme.dev/Project:projects/ledger", "editor", BOB));
    callAndStopOnFailure(
        new ExpectStatus(GrpcStatus.PERMISSION_DENIED, new ListGrants(BOB, "acme.dev/Project:projects/ledger")),
        Requirement.GRANT_LIST);
  }
}

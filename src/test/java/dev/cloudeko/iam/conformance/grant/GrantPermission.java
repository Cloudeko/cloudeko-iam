package dev.cloudeko.iam.conformance.grant;

import static dev.cloudeko.iam.IamFixture.ANNE;
import static dev.cloudeko.iam.IamFixture.BOB;
import static dev.cloudeko.iam.IamFixture.CAROL;

import dev.cloudeko.iam.conformance.AccessModule;
import dev.cloudeko.iam.conformance.Requirement;
import dev.cloudeko.iam.conformance.Summary;
import dev.cloudeko.iam.conformance.condition.ExpectStatus;
import dev.cloudeko.iam.conformance.condition.GrantRelation;
import dev.cloudeko.iam.conformance.condition.Revoke;
import io.vertx.grpc.common.GrpcStatus;

@Summary("Granting and revoking need the type's grant permission.")
final class GrantPermission extends AccessModule {

  @Override
  protected void run() {
    prepareGroups();
    call(new GrantRelation(ANNE, "acme.dev/Project:projects/ledger", "editor", BOB));
    callAndContinueOnFailure(
        new ExpectStatus(GrpcStatus.PERMISSION_DENIED,
            new GrantRelation(BOB, "acme.dev/Project:projects/ledger", "viewer", CAROL)),
        Requirement.GRANT_PERMISSION);
    callAndContinueOnFailure(
        new ExpectStatus(GrpcStatus.PERMISSION_DENIED, new Revoke(BOB, "acme.dev/Project:projects/ledger", "editor", BOB)),
        Requirement.GRANT_PERMISSION);
    callAndContinueOnFailure(
        new ExpectStatus(GrpcStatus.PERMISSION_DENIED,
            new GrantRelation(BOB, "acme.dev/Project:projects/ledger", "owner", BOB)),
        Requirement.GRANT_PERMISSION);
  }
}

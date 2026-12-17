package dev.cloudeko.iam.conformance.grant;

import static dev.cloudeko.iam.IamFixture.ANNE;

import dev.cloudeko.iam.conformance.AccessModule;
import dev.cloudeko.iam.conformance.Requirement;
import dev.cloudeko.iam.conformance.Summary;
import dev.cloudeko.iam.conformance.condition.ExpectStatus;
import dev.cloudeko.iam.conformance.condition.GrantRelation;
import io.vertx.grpc.common.GrpcStatus;
import java.util.List;

@Summary("A grantee is of a type that the relation takes.")
final class GranteeType extends AccessModule {

  @Override
  protected void run() {
    prepareGroups();
    for (String grantee : List.of("iam.cloudeko.dev/Account:*", "acme.dev/Project:projects/payroll",
        "acme.dev/Group:groups/finance",
        "acme.dev/Group:groups/finance#manager",
        "folder:docs", "bob", "", "iam.cloudeko.dev/Account:accounts/bob#member",
        "acme.dev/Group:groups/finance#", "acme.dev/Group:groups/finance#" + "m".repeat(51),
        "acme.dev/Group:groups/finance#mem ber", "acme.dev/Group:groups/finance:v2#member",
        "iam.cloudeko.dev/Account:accounts/bob carol", "iam.cloudeko.dev/Account:" + "b".repeat(512))) {
      callAndContinueOnFailure(
          new ExpectStatus(GrpcStatus.INVALID_ARGUMENT, new GrantRelation(ANNE, "acme.dev/Project:projects/ledger", "owner",
              grantee)),
          Requirement.GRANT_GRANTEE);
    }
  }
}

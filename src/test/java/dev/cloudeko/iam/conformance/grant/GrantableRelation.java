package dev.cloudeko.iam.conformance.grant;

import static dev.cloudeko.iam.IamFixture.ANNE;
import static dev.cloudeko.iam.IamFixture.BOB;

import dev.cloudeko.iam.conformance.AccessModule;
import dev.cloudeko.iam.conformance.Requirement;
import dev.cloudeko.iam.conformance.Summary;
import dev.cloudeko.iam.conformance.condition.ExpectStatus;
import dev.cloudeko.iam.conformance.condition.GrantRelation;
import io.vertx.grpc.common.GrpcStatus;
import java.util.List;

@Summary("Only a grantable relation is granted.")
final class GrantableRelation extends AccessModule {

  @Override
  protected void run() {
    prepareGroups();
    for (String relation : List.of("can_view", "can_edit", "flies", "parent", "")) {
      callAndContinueOnFailure(
          new ExpectStatus(GrpcStatus.INVALID_ARGUMENT, new GrantRelation(ANNE, "acme.dev/Project:projects/ledger", relation,
              BOB)),
          Requirement.GRANT_RELATION);
    }
  }
}

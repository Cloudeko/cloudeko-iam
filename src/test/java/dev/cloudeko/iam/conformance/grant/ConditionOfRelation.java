package dev.cloudeko.iam.conformance.grant;

import static dev.cloudeko.iam.IamFixture.ANNE;
import static dev.cloudeko.iam.IamFixture.BOB;

import dev.cloudeko.iam.conformance.AccessModule;
import dev.cloudeko.iam.conformance.Requirement;
import dev.cloudeko.iam.conformance.Summary;
import dev.cloudeko.iam.conformance.condition.ExpectStatus;
import dev.cloudeko.iam.conformance.condition.GrantWithCondition;
import io.vertx.grpc.common.GrpcStatus;
import java.util.Map;

@Summary("A condition goes only on a relation that takes it.")
final class ConditionOfRelation extends AccessModule {

  @Override
  protected void run() {
    prepareGroups();
    callAndStopOnFailure(
        new ExpectStatus(GrpcStatus.INVALID_ARGUMENT,
            new GrantWithCondition(ANNE, "acme.dev/Project:projects/ledger", "viewer", BOB,
                "not_expired", Map.of("expires_at", "2026-06-01T00:00:00Z"))),
        Requirement.GRANT_CONDITION);
  }
}

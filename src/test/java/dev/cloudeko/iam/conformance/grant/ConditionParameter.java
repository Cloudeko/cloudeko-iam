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

@Summary("A condition's values have the types of its parameters.")
final class ConditionParameter extends AccessModule {

  @Override
  protected void run() {
    prepareGroups();
    callAndContinueOnFailure(
        new ExpectStatus(GrpcStatus.INVALID_ARGUMENT, new GrantWithCondition(ANNE, "acme.dev/Project:projects/ledger", "editor",
            BOB, "not_expired", Map.of("expires_at", "next week"))),
        Requirement.GRANT_CONDITION);
    callAndContinueOnFailure(
        new ExpectStatus(GrpcStatus.INVALID_ARGUMENT, new GrantWithCondition(ANNE, "acme.dev/Project:projects/ledger", "editor",
            BOB, "not_expired", Map.of("budget", 3))),
        Requirement.GRANT_CONDITION);
  }
}

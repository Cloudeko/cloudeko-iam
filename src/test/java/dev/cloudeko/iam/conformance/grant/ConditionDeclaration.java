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

@Summary("A condition is one that the declaration declares.")
final class ConditionDeclaration extends AccessModule {

  @Override
  protected void run() {
    prepareGroups();
    callAndStopOnFailure(
        new ExpectStatus(GrpcStatus.INVALID_ARGUMENT,
            new GrantWithCondition(ANNE, "acme.dev/Project:projects/ledger", "editor", BOB,
                "on_weekdays", Map.of())),
        Requirement.GRANT_CONDITION);
  }
}

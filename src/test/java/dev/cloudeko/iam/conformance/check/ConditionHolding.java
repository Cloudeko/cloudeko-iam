package dev.cloudeko.iam.conformance.check;

import static dev.cloudeko.iam.IamFixture.ANNE;
import static dev.cloudeko.iam.IamFixture.BOB;

import dev.cloudeko.iam.conformance.AccessModule;
import dev.cloudeko.iam.conformance.Requirement;
import dev.cloudeko.iam.conformance.Summary;
import dev.cloudeko.iam.conformance.condition.Check;
import dev.cloudeko.iam.conformance.condition.ExpectCheckAnswer;
import dev.cloudeko.iam.conformance.condition.GrantWithCondition;
import java.util.List;
import java.util.Map;

@Summary("A condition holds until it no longer does.")
final class ConditionHolding extends AccessModule {

  @Override
  protected void run() {
    prepareLedger();
    call(new GrantWithCondition(ANNE, "acme.dev/Project:projects/ledger", "editor", BOB, "not_expired", Map.of("expires_at",
        "2026-06-01T00:00:00Z")));
    for (String time : List.of("2026-05-01T00:00:00Z", "2026-06-01T00:00:00Z", "2026-07-01T00:00:00Z")) {
      call(new Check(ANNE, BOB, "acme.dev/Project:projects/ledger", "can_edit", Check.at(time)));
      callAndContinueOnFailure(new ExpectCheckAnswer(time.startsWith("2026-05")), Requirement.ACCESS_CONDITION);
    }
  }
}

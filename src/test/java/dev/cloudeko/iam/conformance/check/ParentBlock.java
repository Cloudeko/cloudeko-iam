package dev.cloudeko.iam.conformance.check;

import static dev.cloudeko.iam.IamFixture.ANNE;
import static dev.cloudeko.iam.IamFixture.BOB;

import dev.cloudeko.iam.conformance.AccessModule;
import dev.cloudeko.iam.conformance.Requirement;
import dev.cloudeko.iam.conformance.Summary;
import dev.cloudeko.iam.conformance.condition.Check;
import dev.cloudeko.iam.conformance.condition.ExpectCheckAnswer;
import dev.cloudeko.iam.conformance.condition.GrantRelation;

@Summary("A block on the organization overrides a grant on the project.")
final class ParentBlock extends AccessModule {

  @Override
  protected void run() {
    prepareLedger();
    call(new GrantRelation(ANNE, "acme.dev/Project:projects/ledger", "editor", BOB));
    call(new GrantRelation(ANNE, "acme.dev/Organization:organizations/acme", "blocked", BOB));
    call(new Check(ANNE, BOB, "acme.dev/Project:projects/ledger", "can_edit"));
    callAndContinueOnFailure(new ExpectCheckAnswer(false), Requirement.ACCESS_HIERARCHY);
    call(new Check(ANNE, BOB, "acme.dev/Project:projects/ledger", "editor"));
    callAndContinueOnFailure(new ExpectCheckAnswer(true), Requirement.ACCESS_HIERARCHY);
  }
}

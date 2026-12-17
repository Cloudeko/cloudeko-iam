package dev.cloudeko.iam.conformance.check;

import static dev.cloudeko.iam.IamFixture.ANNE;
import static dev.cloudeko.iam.IamFixture.BOB;

import dev.cloudeko.iam.conformance.AccessModule;
import dev.cloudeko.iam.conformance.Requirement;
import dev.cloudeko.iam.conformance.Summary;
import dev.cloudeko.iam.conformance.condition.Check;
import dev.cloudeko.iam.conformance.condition.ExpectCheckAnswer;
import dev.cloudeko.iam.conformance.condition.GrantRelation;

@Summary("A subject checks itself without the grant permission.")
final class SelfCheck extends AccessModule {

  @Override
  protected void run() {
    prepareLedger();
    call(new GrantRelation(ANNE, "acme.dev/Organization:organizations/acme", "member", BOB));
    call(new Check(BOB, "acme.dev/Project:projects/ledger", "can_view"));
    callAndContinueOnFailure(new ExpectCheckAnswer(true), Requirement.ACCESS_CHECK);
    call(new Check(BOB, "acme.dev/Project:projects/ledger", "can_edit"));
    callAndContinueOnFailure(new ExpectCheckAnswer(false), Requirement.ACCESS_CHECK);
  }
}

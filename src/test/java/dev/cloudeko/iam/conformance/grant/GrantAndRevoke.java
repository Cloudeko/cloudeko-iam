package dev.cloudeko.iam.conformance.grant;

import static dev.cloudeko.iam.IamFixture.ANNE;
import static dev.cloudeko.iam.IamFixture.BOB;

import dev.cloudeko.iam.conformance.AccessModule;
import dev.cloudeko.iam.conformance.Requirement;
import dev.cloudeko.iam.conformance.Summary;
import dev.cloudeko.iam.conformance.condition.Check;
import dev.cloudeko.iam.conformance.condition.ExpectCheckAnswer;
import dev.cloudeko.iam.conformance.condition.ExpectGrant;
import dev.cloudeko.iam.conformance.condition.GrantRelation;
import dev.cloudeko.iam.conformance.condition.Revoke;

@Summary("A grant gives the relation, and a revoke takes it back.")
final class GrantAndRevoke extends AccessModule {

  @Override
  protected void run() {
    prepareGroups();
    call(new GrantRelation(ANNE, "acme.dev/Project:projects/ledger", "viewer", BOB));
    callAndContinueOnFailure(new ExpectGrant("acme.dev/Project:projects/ledger", "viewer", BOB), Requirement.GRANT_WRITE);
    call(new Check(BOB, "acme.dev/Project:projects/ledger", "can_view"));
    callAndContinueOnFailure(new ExpectCheckAnswer(true), Requirement.GRANT_WRITE);
    call(new Revoke(ANNE, "acme.dev/Project:projects/ledger", "viewer", BOB));
    call(new Check(BOB, "acme.dev/Project:projects/ledger", "can_view"));
    callAndContinueOnFailure(new ExpectCheckAnswer(false), Requirement.GRANT_REVOKE);
  }
}

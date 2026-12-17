package dev.cloudeko.iam.conformance.grant;

import static dev.cloudeko.iam.IamFixture.ANNE;
import static dev.cloudeko.iam.IamFixture.BOB;

import dev.cloudeko.iam.conformance.AccessModule;
import dev.cloudeko.iam.conformance.Requirement;
import dev.cloudeko.iam.conformance.Summary;
import dev.cloudeko.iam.conformance.condition.ExpectGrants;
import dev.cloudeko.iam.conformance.condition.GrantRelation;
import dev.cloudeko.iam.conformance.condition.ListGrants;
import dev.cloudeko.iam.conformance.condition.Revoke;
import java.util.List;

@Summary("Granting twice and revoking twice change nothing.")
final class GrantRepetition extends AccessModule {

  @Override
  protected void run() {
    prepareGroups();
    call(new GrantRelation(ANNE, "acme.dev/Project:projects/ledger", "viewer", BOB));
    callAndContinueOnFailure(new GrantRelation(ANNE, "acme.dev/Project:projects/ledger", "viewer", BOB),
        Requirement.GRANT_WRITE);
    call(new ListGrants(ANNE, "acme.dev/Project:projects/ledger"));
    callAndContinueOnFailure(
        new ExpectGrants(
            List.of("owner iam.cloudeko.dev/Account:accounts/anne", "viewer iam.cloudeko.dev/Account:accounts/bob")),
        Requirement.GRANT_WRITE);
    call(new Revoke(ANNE, "acme.dev/Project:projects/ledger", "viewer", BOB));
    callAndContinueOnFailure(new Revoke(ANNE, "acme.dev/Project:projects/ledger", "viewer", BOB), Requirement.GRANT_REVOKE);
    call(new ListGrants(ANNE, "acme.dev/Project:projects/ledger"));
    callAndContinueOnFailure(new ExpectGrants(List.of("owner iam.cloudeko.dev/Account:accounts/anne")),
        Requirement.GRANT_REVOKE);
  }
}

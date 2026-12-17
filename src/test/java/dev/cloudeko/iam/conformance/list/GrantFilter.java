package dev.cloudeko.iam.conformance.list;

import static dev.cloudeko.iam.IamFixture.ANNE;
import static dev.cloudeko.iam.IamFixture.BOB;
import static dev.cloudeko.iam.IamFixture.CAROL;

import dev.cloudeko.iam.conformance.AccessModule;
import dev.cloudeko.iam.conformance.Requirement;
import dev.cloudeko.iam.conformance.Summary;
import dev.cloudeko.iam.conformance.condition.ExpectGrants;
import dev.cloudeko.iam.conformance.condition.GrantRelation;
import dev.cloudeko.iam.conformance.condition.ListGrants;
import java.util.List;

@Summary("Grants are listed by relation and by grantee.")
final class GrantFilter extends AccessModule {

  @Override
  protected void run() {
    prepareGroups();
    call(new GrantRelation(ANNE, "acme.dev/Project:projects/ledger", "viewer", BOB));
    call(new GrantRelation(ANNE, "acme.dev/Project:projects/ledger", "viewer", CAROL));
    call(new GrantRelation(ANNE, "acme.dev/Project:projects/ledger", "editor", BOB));
    call(new ListGrants(ANNE, "acme.dev/Project:projects/ledger", "viewer", ""));
    callAndContinueOnFailure(
        new ExpectGrants(
            List.of("viewer iam.cloudeko.dev/Account:accounts/bob", "viewer iam.cloudeko.dev/Account:accounts/carol")),
        Requirement.GRANT_LIST);
    call(new ListGrants(ANNE, "acme.dev/Project:projects/ledger", "", BOB));
    callAndContinueOnFailure(
        new ExpectGrants(
            List.of("editor iam.cloudeko.dev/Account:accounts/bob", "viewer iam.cloudeko.dev/Account:accounts/bob")),
        Requirement.GRANT_LIST);
  }
}

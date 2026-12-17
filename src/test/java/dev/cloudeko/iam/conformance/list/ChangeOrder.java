package dev.cloudeko.iam.conformance.list;

import static dev.cloudeko.iam.IamFixture.ANNE;
import static dev.cloudeko.iam.IamFixture.BOB;

import dev.cloudeko.iam.conformance.AccessModule;
import dev.cloudeko.iam.conformance.Requirement;
import dev.cloudeko.iam.conformance.Summary;
import dev.cloudeko.iam.conformance.condition.ExpectChanges;
import dev.cloudeko.iam.conformance.condition.GrantRelation;
import dev.cloudeko.iam.conformance.condition.ListChanges;
import dev.cloudeko.iam.conformance.condition.Revoke;
import java.util.List;

@Summary("Changes are listed oldest first.")
final class ChangeOrder extends AccessModule {

  @Override
  protected void run() {
    prepareGroups();
    call(new GrantRelation(ANNE, "acme.dev/Project:projects/ledger", "viewer", BOB));
    call(new Revoke(ANNE, "acme.dev/Project:projects/ledger", "viewer", BOB));
    call(new ListChanges(ANNE, "acme.dev/Project"));
    callAndStopOnFailure(
        new ExpectChanges(List.of("acme.dev/Project:projects/ledger owner iam.cloudeko.dev/Account:accounts/anne GRANTED",
            "acme.dev/Project:projects/ledger viewer iam.cloudeko.dev/Account:accounts/bob GRANTED",
            "acme.dev/Project:projects/ledger viewer iam.cloudeko.dev/Account:accounts/bob REVOKED")),
        Requirement.CHANGE_LIST);
  }
}

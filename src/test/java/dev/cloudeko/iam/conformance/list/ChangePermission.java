package dev.cloudeko.iam.conformance.list;

import static dev.cloudeko.iam.IamFixture.ANNE;
import static dev.cloudeko.iam.IamFixture.BOB;

import dev.cloudeko.iam.conformance.AccessModule;
import dev.cloudeko.iam.conformance.Requirement;
import dev.cloudeko.iam.conformance.Summary;
import dev.cloudeko.iam.conformance.condition.ExpectChanges;
import dev.cloudeko.iam.conformance.condition.GrantRelation;
import dev.cloudeko.iam.conformance.condition.ListChanges;
import java.util.List;

@Summary("A change is listed only to who may grant on its resource.")
final class ChangePermission extends AccessModule {

  @Override
  protected void run() {
    prepareGroups();
    call(new GrantRelation(ANNE, "acme.dev/Project:projects/ledger", "viewer", BOB));
    call(new ListChanges(BOB, "acme.dev/Project"));
    callAndContinueOnFailure(new ExpectChanges(List.of()), Requirement.CHANGE_LIST);
    call(new ListChanges(ANNE, "acme.dev/Project"));
    callAndContinueOnFailure(
        new ExpectChanges(List.of("acme.dev/Project:projects/ledger owner iam.cloudeko.dev/Account:accounts/anne GRANTED",
            "acme.dev/Project:projects/ledger viewer iam.cloudeko.dev/Account:accounts/bob GRANTED")),
        Requirement.CHANGE_LIST);
  }
}

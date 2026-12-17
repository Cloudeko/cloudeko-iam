package dev.cloudeko.iam.conformance.list;

import static dev.cloudeko.iam.IamFixture.ANNE;
import static dev.cloudeko.iam.IamFixture.BOB;
import static dev.cloudeko.iam.IamFixture.CAROL;

import dev.cloudeko.iam.conformance.AccessModule;
import dev.cloudeko.iam.conformance.Requirement;
import dev.cloudeko.iam.conformance.Summary;
import dev.cloudeko.iam.conformance.condition.ExpectGrantPages;
import dev.cloudeko.iam.conformance.condition.GrantRelation;
import java.util.List;

@Summary("Grants are paged, each once.")
final class GrantPaging extends AccessModule {

  @Override
  protected void run() {
    prepareGroups();
    for (String user : List.of(BOB, CAROL, "iam.cloudeko.dev/Account:accounts/dave",
        "iam.cloudeko.dev/Account:accounts/erin")) {
      call(new GrantRelation(ANNE, "acme.dev/Project:projects/ledger", "viewer", user));
    }
    callAndStopOnFailure(new ExpectGrantPages(ANNE, "acme.dev/Project:projects/ledger", 2,
        List.of(ANNE, BOB, CAROL, "iam.cloudeko.dev/Account:accounts/dave",
            "iam.cloudeko.dev/Account:accounts/erin")),
        Requirement.GRANT_LIST);
  }
}

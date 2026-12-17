package dev.cloudeko.iam.conformance.grant;

import static dev.cloudeko.iam.IamFixture.ANNE;

import dev.cloudeko.iam.conformance.AccessModule;
import dev.cloudeko.iam.conformance.Requirement;
import dev.cloudeko.iam.conformance.Summary;
import dev.cloudeko.iam.conformance.condition.Check;
import dev.cloudeko.iam.conformance.condition.ExpectCheckAnswer;
import dev.cloudeko.iam.conformance.condition.GrantRelation;

@Summary("A wildcard grants every user.")
final class WildcardGrant extends AccessModule {

  @Override
  protected void run() {
    prepareGroups();
    call(new GrantRelation(ANNE, "acme.dev/Project:projects/ledger", "viewer", "iam.cloudeko.dev/Account:*"));
    call(new Check("iam.cloudeko.dev/Account:accounts/anyone", "acme.dev/Project:projects/ledger", "can_view"));
    callAndStopOnFailure(new ExpectCheckAnswer(true), Requirement.GRANT_WRITE);
  }
}

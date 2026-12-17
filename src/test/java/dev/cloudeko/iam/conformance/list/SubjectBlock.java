package dev.cloudeko.iam.conformance.list;

import static dev.cloudeko.iam.IamFixture.ANNE;
import static dev.cloudeko.iam.IamFixture.BOB;

import dev.cloudeko.iam.conformance.AccessModule;
import dev.cloudeko.iam.conformance.Requirement;
import dev.cloudeko.iam.conformance.Summary;
import dev.cloudeko.iam.conformance.condition.ExpectSubjects;
import dev.cloudeko.iam.conformance.condition.GrantRelation;
import dev.cloudeko.iam.conformance.condition.ListSubjects;
import java.util.List;

@Summary("A blocked principal is not a subject.")
final class SubjectBlock extends AccessModule {

  @Override
  protected void run() {
    prepareGroups();
    call(new GrantRelation(ANNE, "acme.dev/Organization:organizations/acme", "member", BOB));
    call(new GrantRelation(ANNE, "acme.dev/Project:projects/ledger", "blocked", BOB));
    call(new ListSubjects(ANNE, "acme.dev/Project:projects/ledger", "can_view", "iam.cloudeko.dev/Account"));
    callAndStopOnFailure(new ExpectSubjects(List.of(ANNE)), Requirement.SUBJECT_LIST);
  }
}

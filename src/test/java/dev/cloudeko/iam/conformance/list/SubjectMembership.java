package dev.cloudeko.iam.conformance.list;

import static dev.cloudeko.iam.IamFixture.ANNE;
import static dev.cloudeko.iam.IamFixture.BOB;
import static dev.cloudeko.iam.IamFixture.CAROL;

import dev.cloudeko.iam.conformance.AccessModule;
import dev.cloudeko.iam.conformance.Requirement;
import dev.cloudeko.iam.conformance.Summary;
import dev.cloudeko.iam.conformance.condition.ExpectSubjects;
import dev.cloudeko.iam.conformance.condition.GrantRelation;
import dev.cloudeko.iam.conformance.condition.ListSubjects;
import java.util.List;

@Summary("Subjects include the members of groups and of ancestors.")
final class SubjectMembership extends AccessModule {

  @Override
  protected void run() {
    prepareGroups();
    call(new GrantRelation(ANNE, "acme.dev/Organization:organizations/acme", "member", BOB));
    call(new GrantRelation(ANNE, "acme.dev/Group:groups/finance", "member", CAROL));
    call(new GrantRelation(ANNE, "acme.dev/Project:projects/ledger", "viewer", "acme.dev/Group:groups/finance#member"));
    call(new ListSubjects(ANNE, "acme.dev/Project:projects/ledger", "can_view", "iam.cloudeko.dev/Account"));
    callAndContinueOnFailure(new ExpectSubjects(List.of(ANNE, BOB, CAROL)), Requirement.SUBJECT_LIST);
    call(new ListSubjects(ANNE, "acme.dev/Project:projects/ledger", "viewer", "acme.dev/Group#member"));
    callAndContinueOnFailure(new ExpectSubjects(List.of("acme.dev/Group:groups/finance#member")), Requirement.SUBJECT_LIST);
  }
}

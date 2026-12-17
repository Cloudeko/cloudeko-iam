package dev.cloudeko.iam.conformance.object;

import static dev.cloudeko.iam.IamFixture.ANNE;
import static dev.cloudeko.iam.IamFixture.BOB;

import dev.cloudeko.iam.conformance.AccessModule;
import dev.cloudeko.iam.conformance.Requirement;
import dev.cloudeko.iam.conformance.Summary;
import dev.cloudeko.iam.conformance.condition.Check;
import dev.cloudeko.iam.conformance.condition.CreateObject;
import dev.cloudeko.iam.conformance.condition.ExpectCheckAnswer;
import dev.cloudeko.iam.conformance.condition.GrantRelation;

@Summary("A resource under a parent inherits what is granted on the parent.")
final class ParentInheritance extends AccessModule {

  @Override
  protected void run() {
    call(new CreateObject(ANNE, "acme.dev/Organization:organizations/acme", ""));
    call(new GrantRelation(ANNE, "acme.dev/Organization:organizations/acme", "member", BOB));
    callAndStopOnFailure(new CreateObject(ANNE, "acme.dev/Project:projects/ledger", "acme.dev/Organization:organizations/acme"),
        Requirement.OBJECT_CREATE);
    call(new Check(BOB, "acme.dev/Project:projects/ledger", "can_view"));
    callAndContinueOnFailure(new ExpectCheckAnswer(true), Requirement.OBJECT_CREATE);
    call(new Check(ANNE, "acme.dev/Project:projects/ledger", "owner"));
    callAndContinueOnFailure(new ExpectCheckAnswer(true), Requirement.OBJECT_CREATE);
  }
}

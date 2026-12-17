package dev.cloudeko.iam.conformance.object;

import static dev.cloudeko.iam.IamFixture.ANNE;
import static dev.cloudeko.iam.IamFixture.BOB;

import dev.cloudeko.iam.conformance.AccessModule;
import dev.cloudeko.iam.conformance.Requirement;
import dev.cloudeko.iam.conformance.Summary;
import dev.cloudeko.iam.conformance.condition.CreateObject;
import dev.cloudeko.iam.conformance.condition.ExpectObjects;
import dev.cloudeko.iam.conformance.condition.GrantRelation;
import dev.cloudeko.iam.conformance.condition.ListObjects;
import java.util.List;

@Summary("The objects of a type are those the subject has the permission on, through its parents too.")
final class ObjectList extends AccessModule {

  @Override
  protected void run() {
    prepareLedger();
    call(new CreateObject(ANNE, "acme.dev/Project:projects/payroll", "acme.dev/Organization:organizations/acme"));
    call(new CreateObject(BOB, "acme.dev/Organization:organizations/globex", ""));
    call(new CreateObject(BOB, "acme.dev/Project:projects/mars", "acme.dev/Organization:organizations/globex"));
    call(new GrantRelation(BOB, "acme.dev/Project:projects/mars", "viewer", ANNE));
    call(new ListObjects(ANNE, "acme.dev/Project", "can_view"));
    callAndContinueOnFailure(
        new ExpectObjects(
            List.of("acme.dev/Project:projects/ledger", "acme.dev/Project:projects/mars", "acme.dev/Project:projects/payroll")),
        Requirement.OBJECT_LIST);
    call(new ListObjects(BOB, "acme.dev/Project", "can_view"));
    callAndContinueOnFailure(new ExpectObjects(List.of("acme.dev/Project:projects/mars")), Requirement.OBJECT_LIST);
  }
}

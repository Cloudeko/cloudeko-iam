package dev.cloudeko.iam.conformance.list;

import static dev.cloudeko.iam.IamFixture.ANNE;
import static dev.cloudeko.iam.IamFixture.BOB;

import dev.cloudeko.iam.conformance.AccessModule;
import dev.cloudeko.iam.conformance.Requirement;
import dev.cloudeko.iam.conformance.Summary;
import dev.cloudeko.iam.conformance.condition.ExpectStatus;
import dev.cloudeko.iam.conformance.condition.GrantRelation;
import dev.cloudeko.iam.conformance.condition.ListSubjects;
import io.vertx.grpc.common.GrpcStatus;

@Summary("Listing subjects needs a type and the grant permission.")
final class SubjectListRefusal extends AccessModule {

  @Override
  protected void run() {
    prepareGroups();
    call(new GrantRelation(ANNE, "acme.dev/Project:projects/ledger", "viewer", BOB));
    callAndContinueOnFailure(
        new ExpectStatus(GrpcStatus.INVALID_ARGUMENT,
            new ListSubjects(ANNE, "acme.dev/Project:projects/ledger", "can_view", "")),
        Requirement.SUBJECT_LIST);
    callAndContinueOnFailure(
        new ExpectStatus(GrpcStatus.PERMISSION_DENIED, new ListSubjects(BOB, "acme.dev/Project:projects/ledger", "can_view",
            "iam.cloudeko.dev/Account")),
        Requirement.SUBJECT_LIST);
    callAndContinueOnFailure(
        new ExpectStatus(GrpcStatus.INVALID_ARGUMENT,
            new ListSubjects(ANNE, "acme.dev/Project:projects/ledger", "flies", "iam.cloudeko.dev/Account")),
        Requirement.SUBJECT_LIST);
  }
}

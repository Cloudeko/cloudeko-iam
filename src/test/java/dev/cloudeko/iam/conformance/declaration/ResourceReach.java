package dev.cloudeko.iam.conformance.declaration;

import static dev.cloudeko.iam.IamFixture.ANNE;

import dev.cloudeko.iam.conformance.ConformanceModule;
import dev.cloudeko.iam.conformance.Requirement;
import dev.cloudeko.iam.conformance.Summary;
import dev.cloudeko.iam.conformance.condition.CreateObject;
import dev.cloudeko.iam.conformance.condition.ExpectLatestDeclaration;
import dev.cloudeko.iam.conformance.condition.ExpectStatus;
import dev.cloudeko.iam.conformance.condition.ReadDeclaration;
import dev.cloudeko.iam.conformance.condition.TypeChange;
import dev.cloudeko.iam.conformance.condition.WriteTypeChange;
import io.vertx.grpc.common.GrpcStatus;
import java.util.List;

@Summary("A declaration that changes what finds the known resources of a type is refused, and one that changes a type"
    + " without resources is written.")
final class ResourceReach extends ConformanceModule {

  @Override
  protected void run() {
    call(new CreateObject(ANNE, "acme.dev/Organization:organizations/acme", ""));
    call(new CreateObject(ANNE, "acme.dev/Project:projects/ledger", "acme.dev/Organization:organizations/acme"));
    call(new ReadDeclaration(""));
    for (TypeChange change : List.of(TypeChange.PROJECT_DROP, TypeChange.ORGANIZATION_PARENTS)) {
      callAndContinueOnFailure(new ExpectStatus(GrpcStatus.FAILED_PRECONDITION, new WriteTypeChange(change)),
          Requirement.DECLARATION_REACH);
    }
    callAndStopOnFailure(new ExpectLatestDeclaration(false), Requirement.DECLARATION_REACH);
    callAndStopOnFailure(new WriteTypeChange(TypeChange.ROLE_PARENTS), Requirement.DECLARATION_REACH);
    callAndStopOnFailure(new ExpectLatestDeclaration(true), Requirement.DECLARATION_REACH);
  }
}

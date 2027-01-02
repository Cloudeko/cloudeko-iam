package dev.cloudeko.iam.conformance.declaration;

import dev.cloudeko.iam.conformance.ConformanceModule;
import dev.cloudeko.iam.conformance.Requirement;
import dev.cloudeko.iam.conformance.Summary;
import dev.cloudeko.iam.conformance.condition.DeclarationChange;
import dev.cloudeko.iam.conformance.condition.ExpectLatestDeclaration;
import dev.cloudeko.iam.conformance.condition.ExpectStatus;
import dev.cloudeko.iam.conformance.condition.ReadDeclaration;
import dev.cloudeko.iam.conformance.condition.ReadStore;
import dev.cloudeko.iam.conformance.condition.WriteDeclaration;
import dev.cloudeko.iam.conformance.condition.WriteDeclarationDuringAnother;
import io.vertx.grpc.common.GrpcStatus;

@Summary("A declaration written while another is stored fails, and the other becomes the latest.")
final class SimultaneousDeclarations extends ConformanceModule {

  @Override
  protected void run() {
    call(new ReadDeclaration(""));
    callAndStopOnFailure(new ExpectStatus(GrpcStatus.ABORTED, new WriteDeclarationDuringAnother()),
        Requirement.DECLARATION_CONFLICT);
    callAndStopOnFailure(new ExpectLatestDeclaration(true), Requirement.DECLARATION_CONFLICT);
    callAndStopOnFailure(new ReadStore(), Requirement.DECLARATION_CONFLICT);

    call(new ReadDeclaration(""));
    callAndStopOnFailure(new WriteDeclaration(DeclarationChange.EDITOR_CREATES), Requirement.DECLARATION_CONFLICT);
    callAndStopOnFailure(new ExpectLatestDeclaration(true), Requirement.DECLARATION_CONFLICT);
  }
}

package dev.cloudeko.iam.conformance.declaration;

import dev.cloudeko.iam.conformance.ConformanceModule;
import dev.cloudeko.iam.conformance.Requirement;
import dev.cloudeko.iam.conformance.Summary;
import dev.cloudeko.iam.conformance.condition.ExpectLatestDeclaration;
import dev.cloudeko.iam.conformance.condition.ExpectStatus;
import dev.cloudeko.iam.conformance.condition.ForgetDeclarations;
import dev.cloudeko.iam.conformance.condition.ReadDeclaration;
import dev.cloudeko.iam.conformance.condition.ReadStore;
import dev.cloudeko.iam.conformance.condition.WriteDeclarationDuringAnother;
import io.vertx.grpc.common.GrpcStatus;

@Summary("A first declaration written while another is stored fails, and leaves no store of grants.")
final class SimultaneousFirstDeclarations extends ConformanceModule {

  @Override
  protected void run() {
    call(new ReadDeclaration(""));
    call(new ForgetDeclarations());
    callAndStopOnFailure(new ExpectStatus(GrpcStatus.ABORTED, new WriteDeclarationDuringAnother()),
        Requirement.DECLARATION_CONFLICT);
    callAndStopOnFailure(new ExpectLatestDeclaration(true), Requirement.DECLARATION_CONFLICT);
    callAndStopOnFailure(new ExpectStatus(GrpcStatus.NOT_FOUND, new ReadStore()), Requirement.DECLARATION_CONFLICT);
  }
}

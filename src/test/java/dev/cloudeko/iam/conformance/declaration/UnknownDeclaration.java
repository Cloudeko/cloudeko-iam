package dev.cloudeko.iam.conformance.declaration;

import dev.cloudeko.iam.conformance.ConformanceModule;
import dev.cloudeko.iam.conformance.Requirement;
import dev.cloudeko.iam.conformance.Summary;
import dev.cloudeko.iam.conformance.condition.ExpectStatus;
import dev.cloudeko.iam.conformance.condition.ReadDeclaration;
import io.vertx.grpc.common.GrpcStatus;

@Summary("An unknown id is not found.")
final class UnknownDeclaration extends ConformanceModule {

  @Override
  protected void run() {
    callAndStopOnFailure(new ExpectStatus(GrpcStatus.NOT_FOUND, new ReadDeclaration("00000000-0000-0000-0000-000000000000")),
        Requirement.DECLARATION_READ);
  }
}

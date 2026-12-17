package dev.cloudeko.iam.conformance.declaration;

import dev.cloudeko.iam.conformance.ConformanceModule;
import dev.cloudeko.iam.conformance.Requirement;
import dev.cloudeko.iam.conformance.Summary;
import dev.cloudeko.iam.conformance.condition.DeclarationChange;
import dev.cloudeko.iam.conformance.condition.ExpectStatus;
import dev.cloudeko.iam.conformance.condition.WriteDeclaration;
import io.vertx.grpc.common.GrpcStatus;

@Summary("A declaration without the types that its exchanges need is refused.")
final class DeclarationWithoutAccount extends ConformanceModule {

  @Override
  protected void run() {
    callAndStopOnFailure(new ExpectStatus(GrpcStatus.INVALID_ARGUMENT, new WriteDeclaration(DeclarationChange.EXCHANGES_ONLY)),
        Requirement.DECLARATION_RULES);
  }
}

package dev.cloudeko.iam.conformance.declaration;

import dev.cloudeko.iam.conformance.ConformanceModule;
import dev.cloudeko.iam.conformance.Requirement;
import dev.cloudeko.iam.conformance.Summary;
import dev.cloudeko.iam.conformance.condition.DeclarationChange;
import dev.cloudeko.iam.conformance.condition.ExpectLatestDeclaration;
import dev.cloudeko.iam.conformance.condition.ExpectStatus;
import dev.cloudeko.iam.conformance.condition.ReadDeclaration;
import dev.cloudeko.iam.conformance.condition.WriteDeclaration;
import io.vertx.grpc.common.GrpcStatus;

@Summary("A declaration that breaks a rule is refused, and the latest stays.")
final class DeclarationRefusal extends ConformanceModule {

  @Override
  protected void run() {
    call(new ReadDeclaration(""));
    callAndStopOnFailure(new ExpectStatus(GrpcStatus.INVALID_ARGUMENT, new WriteDeclaration(DeclarationChange.EMPTY_TYPE)),
        Requirement.DECLARATION_RULES);
    callAndStopOnFailure(new ExpectLatestDeclaration(false), Requirement.DECLARATION_RULES);
  }
}

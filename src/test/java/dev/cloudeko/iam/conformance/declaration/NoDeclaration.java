package dev.cloudeko.iam.conformance.declaration;

import static dev.cloudeko.iam.IamFixture.ANNE;

import dev.cloudeko.iam.conformance.ConformanceModule;
import dev.cloudeko.iam.conformance.Requirement;
import dev.cloudeko.iam.conformance.Summary;
import dev.cloudeko.iam.conformance.condition.AuthenticateToken;
import dev.cloudeko.iam.conformance.condition.CreateObject;
import dev.cloudeko.iam.conformance.condition.ExpectStatus;
import dev.cloudeko.iam.conformance.condition.ForgetDeclarations;
import dev.cloudeko.iam.conformance.condition.ReadDeclaration;
import io.vertx.grpc.common.GrpcStatus;

@Summary("Before any declaration, reading finds none and every other call fails its precondition.")
final class NoDeclaration extends ConformanceModule {

  @Override
  protected void run() {
    call(new ForgetDeclarations());
    callAndContinueOnFailure(new ExpectStatus(GrpcStatus.NOT_FOUND, new ReadDeclaration("")), Requirement.DECLARATION_NONE);
    callAndContinueOnFailure(
        new ExpectStatus(GrpcStatus.FAILED_PRECONDITION,
            new CreateObject(ANNE, "acme.dev/Organization:organizations/acme", "")),
        Requirement.DECLARATION_NONE);
    callAndContinueOnFailure(new ExpectStatus(GrpcStatus.FAILED_PRECONDITION, new AuthenticateToken("x.y")),
        Requirement.DECLARATION_NONE);
  }
}

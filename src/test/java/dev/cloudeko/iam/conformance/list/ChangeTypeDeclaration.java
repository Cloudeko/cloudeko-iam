package dev.cloudeko.iam.conformance.list;

import static dev.cloudeko.iam.IamFixture.ANNE;

import dev.cloudeko.iam.conformance.AccessModule;
import dev.cloudeko.iam.conformance.Requirement;
import dev.cloudeko.iam.conformance.Summary;
import dev.cloudeko.iam.conformance.condition.ExpectStatus;
import dev.cloudeko.iam.conformance.condition.ListChanges;
import io.vertx.grpc.common.GrpcStatus;

@Summary("A type that is not declared is refused.")
final class ChangeTypeDeclaration extends AccessModule {

  @Override
  protected void run() {
    prepareGroups();
    callAndStopOnFailure(new ExpectStatus(GrpcStatus.INVALID_ARGUMENT, new ListChanges(ANNE, "acme.dev/Folder")),
        Requirement.CHANGE_LIST);
  }
}

package dev.cloudeko.iam.conformance.object;

import static dev.cloudeko.iam.IamFixture.ANNE;

import dev.cloudeko.iam.conformance.AccessModule;
import dev.cloudeko.iam.conformance.Requirement;
import dev.cloudeko.iam.conformance.Summary;
import dev.cloudeko.iam.conformance.condition.CreateObject;
import dev.cloudeko.iam.conformance.condition.ExpectStatus;
import io.vertx.grpc.common.GrpcStatus;

@Summary("CreateObject makes no account or key, which their own services create.")
final class ObjectOfOwnType extends AccessModule {

  @Override
  protected void run() {
    call(new CreateObject(ANNE, "acme.dev/Organization:organizations/acme", ""));
    callAndContinueOnFailure(
        new ExpectStatus(GrpcStatus.INVALID_ARGUMENT, new CreateObject(ANNE, "iam.cloudeko.dev/Account:accounts/squat",
            "")),
        Requirement.OBJECT_OWN_TYPES);
    callAndContinueOnFailure(
        new ExpectStatus(GrpcStatus.INVALID_ARGUMENT, new CreateObject(ANNE, "iam.cloudeko.dev/Key:keys/squat",
            "acme.dev/Organization:organizations/acme")),
        Requirement.OBJECT_OWN_TYPES);
  }
}

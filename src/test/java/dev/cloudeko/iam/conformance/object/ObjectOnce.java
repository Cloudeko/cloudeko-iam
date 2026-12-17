package dev.cloudeko.iam.conformance.object;

import static dev.cloudeko.iam.IamFixture.ANNE;
import static dev.cloudeko.iam.IamFixture.BOB;

import dev.cloudeko.iam.conformance.AccessModule;
import dev.cloudeko.iam.conformance.Requirement;
import dev.cloudeko.iam.conformance.Summary;
import dev.cloudeko.iam.conformance.condition.Check;
import dev.cloudeko.iam.conformance.condition.CreateObject;
import dev.cloudeko.iam.conformance.condition.ExpectCheckAnswer;
import dev.cloudeko.iam.conformance.condition.ExpectStatus;
import io.vertx.grpc.common.GrpcStatus;

@Summary("A resource is made known once.")
final class ObjectOnce extends AccessModule {

  @Override
  protected void run() {
    call(new CreateObject(ANNE, "acme.dev/Organization:organizations/acme", ""));
    callAndContinueOnFailure(
        new ExpectStatus(GrpcStatus.ALREADY_EXISTS, new CreateObject(BOB, "acme.dev/Organization:organizations/acme", "")),
        Requirement.OBJECT_CREATE);
    call(new Check(BOB, "acme.dev/Organization:organizations/acme", "admin"));
    callAndContinueOnFailure(new ExpectCheckAnswer(false), Requirement.OBJECT_CREATE);
  }
}

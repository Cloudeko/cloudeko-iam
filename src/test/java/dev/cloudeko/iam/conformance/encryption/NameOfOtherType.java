package dev.cloudeko.iam.conformance.encryption;

import static dev.cloudeko.iam.IamFixture.ANNE;

import dev.cloudeko.iam.conformance.KeyModule;
import dev.cloudeko.iam.conformance.Requirement;
import dev.cloudeko.iam.conformance.Summary;
import dev.cloudeko.iam.conformance.condition.Encrypt;
import dev.cloudeko.iam.conformance.condition.ExpectStatus;
import io.vertx.grpc.common.GrpcStatus;

@Summary("A name that is not a key's is refused.")
final class NameOfOtherType extends KeyModule {

  @Override
  protected void run() {
    preparePayments();
    callAndStopOnFailure(
        new ExpectStatus(GrpcStatus.INVALID_ARGUMENT, new Encrypt(ANNE, "acme.dev/Organization:organizations/acme", "x", "")),
        Requirement.KEY_NAME);
  }
}

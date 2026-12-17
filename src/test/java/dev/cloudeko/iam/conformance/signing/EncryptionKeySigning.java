package dev.cloudeko.iam.conformance.signing;

import static dev.cloudeko.iam.IamFixture.ANNE;

import dev.cloudeko.iam.conformance.KeyModule;
import dev.cloudeko.iam.conformance.Requirement;
import dev.cloudeko.iam.conformance.Summary;
import dev.cloudeko.iam.conformance.condition.ExpectStatus;
import dev.cloudeko.iam.conformance.condition.SignToken;
import io.vertx.grpc.common.GrpcStatus;

@Summary("An encryption key does not sign.")
final class EncryptionKeySigning extends KeyModule {

  @Override
  protected void run() {
    preparePayments();
    callAndStopOnFailure(new ExpectStatus(GrpcStatus.FAILED_PRECONDITION, new SignToken(ANNE, "keys/payments", 600, "at+jwt")),
        Requirement.KEY_PURPOSE);
  }
}

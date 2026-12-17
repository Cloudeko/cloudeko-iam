package dev.cloudeko.iam.conformance.encryption;

import static dev.cloudeko.iam.IamFixture.ANNE;

import dev.cloudeko.iam.conformance.KeyModule;
import dev.cloudeko.iam.conformance.Requirement;
import dev.cloudeko.iam.conformance.Summary;
import dev.cloudeko.iam.conformance.condition.CreateKey;
import dev.cloudeko.iam.conformance.condition.Encrypt;
import dev.cloudeko.iam.conformance.condition.ExpectStatus;
import dev.cloudeko.iam.crypto.v1.Algorithm;
import io.vertx.grpc.common.GrpcStatus;

@Summary("Only an encryption key encrypts.")
final class EncryptionPurpose extends KeyModule {

  @Override
  protected void run() {
    preparePayments();
    call(new CreateKey("acme.dev/Organization:organizations/acme", "codes", Algorithm.HMAC_SHA256));
    call(new CreateKey("acme.dev/Organization:organizations/acme", "oauth", Algorithm.ES256));
    callAndContinueOnFailure(new ExpectStatus(GrpcStatus.FAILED_PRECONDITION, new Encrypt(ANNE, "keys/codes", "x", "")),
        Requirement.KEY_PURPOSE);
    callAndContinueOnFailure(new ExpectStatus(GrpcStatus.FAILED_PRECONDITION, new Encrypt(ANNE, "keys/oauth", "x", "")),
        Requirement.KEY_PURPOSE);
  }
}

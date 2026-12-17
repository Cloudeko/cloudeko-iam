package dev.cloudeko.iam.conformance.encryption;

import static dev.cloudeko.iam.IamFixture.ANNE;

import dev.cloudeko.iam.conformance.KeyModule;
import dev.cloudeko.iam.conformance.Requirement;
import dev.cloudeko.iam.conformance.Summary;
import dev.cloudeko.iam.conformance.Value;
import dev.cloudeko.iam.conformance.condition.CreateKey;
import dev.cloudeko.iam.conformance.condition.Decrypt;
import dev.cloudeko.iam.conformance.condition.Encrypt;
import dev.cloudeko.iam.conformance.condition.ExpectStatus;
import dev.cloudeko.iam.crypto.v1.Algorithm;
import io.vertx.grpc.common.GrpcStatus;

@Summary("A ciphertext decrypts only with the key that made it.")
final class CiphertextOfOtherKey extends KeyModule {

  @Override
  protected void run() {
    preparePayments();
    call(new CreateKey("acme.dev/Organization:organizations/acme", "billing", Algorithm.AES256_GCM));
    call(new Encrypt(ANNE, "keys/payments", "card", "a"));
    callAndStopOnFailure(
        new ExpectStatus(GrpcStatus.INVALID_ARGUMENT, new Decrypt(ANNE, "keys/billing", Value.CIPHERTEXT, "a")),
        Requirement.KEY_TAMPERING);
  }
}

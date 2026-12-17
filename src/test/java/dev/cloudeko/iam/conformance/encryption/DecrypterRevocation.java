package dev.cloudeko.iam.conformance.encryption;

import static dev.cloudeko.iam.IamFixture.ANNE;
import static dev.cloudeko.iam.IamFixture.BOB;

import dev.cloudeko.iam.conformance.KeyModule;
import dev.cloudeko.iam.conformance.Requirement;
import dev.cloudeko.iam.conformance.Summary;
import dev.cloudeko.iam.conformance.Value;
import dev.cloudeko.iam.conformance.condition.Decrypt;
import dev.cloudeko.iam.conformance.condition.Encrypt;
import dev.cloudeko.iam.conformance.condition.ExpectStatus;
import dev.cloudeko.iam.conformance.condition.GrantRelation;
import dev.cloudeko.iam.conformance.condition.Revoke;
import io.vertx.grpc.common.GrpcStatus;

@Summary("A revoked decrypter no longer decrypts.")
final class DecrypterRevocation extends KeyModule {

  @Override
  protected void run() {
    preparePayments();
    call(new Encrypt(ANNE, "keys/payments", "card", "a"));
    call(new GrantRelation(ANNE, "iam.cloudeko.dev/Key:keys/payments", "decrypter", BOB));
    call(new Revoke(ANNE, "iam.cloudeko.dev/Key:keys/payments", "decrypter", BOB));
    callAndStopOnFailure(
        new ExpectStatus(GrpcStatus.PERMISSION_DENIED, new Decrypt(BOB, "keys/payments", Value.CIPHERTEXT, "a")),
        Requirement.KEY_PERMISSION);
  }
}

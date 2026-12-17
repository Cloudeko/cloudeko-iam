package dev.cloudeko.iam.conformance.encryption;

import static dev.cloudeko.iam.IamFixture.ANNE;
import static dev.cloudeko.iam.IamFixture.BOB;
import static dev.cloudeko.iam.IamFixture.CAROL;

import dev.cloudeko.iam.conformance.KeyModule;
import dev.cloudeko.iam.conformance.Requirement;
import dev.cloudeko.iam.conformance.Summary;
import dev.cloudeko.iam.conformance.Value;
import dev.cloudeko.iam.conformance.condition.Decrypt;
import dev.cloudeko.iam.conformance.condition.Encrypt;
import dev.cloudeko.iam.conformance.condition.ExpectPlaintext;
import dev.cloudeko.iam.conformance.condition.ExpectStatus;
import dev.cloudeko.iam.conformance.condition.GrantRelation;
import dev.cloudeko.iam.conformance.condition.KeepCiphertext;
import io.vertx.grpc.common.GrpcStatus;

@Summary("A decrypter only decrypts, and an encrypter only encrypts.")
final class KeyRelationSeparation extends KeyModule {

  @Override
  protected void run() {
    preparePayments();
    call(new Encrypt(ANNE, "keys/payments", "card", "a"));
    call(new KeepCiphertext(Value.OLD_CIPHERTEXT));
    call(new GrantRelation(ANNE, "iam.cloudeko.dev/Key:keys/payments", "decrypter", BOB));
    call(new GrantRelation(ANNE, "iam.cloudeko.dev/Key:keys/payments", "encrypter", CAROL));
    callAndContinueOnFailure(new Decrypt(BOB, "keys/payments", Value.OLD_CIPHERTEXT, "a"), Requirement.KEY_PERMISSION);
    callAndContinueOnFailure(new ExpectPlaintext("card"), Requirement.KEY_PERMISSION);
    callAndContinueOnFailure(new ExpectStatus(GrpcStatus.PERMISSION_DENIED, new Encrypt(BOB, "keys/payments", "x", "a")),
        Requirement.KEY_PERMISSION);
    callAndContinueOnFailure(new Encrypt(CAROL, "keys/payments", "x", "a"), Requirement.KEY_PERMISSION);
    callAndContinueOnFailure(
        new ExpectStatus(GrpcStatus.PERMISSION_DENIED, new Decrypt(CAROL, "keys/payments", Value.OLD_CIPHERTEXT,
            "a")),
        Requirement.KEY_PERMISSION);
  }
}

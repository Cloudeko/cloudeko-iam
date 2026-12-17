package dev.cloudeko.iam.conformance.encryption;

import static dev.cloudeko.iam.IamFixture.ANNE;

import dev.cloudeko.iam.conformance.KeyModule;
import dev.cloudeko.iam.conformance.Requirement;
import dev.cloudeko.iam.conformance.Summary;
import dev.cloudeko.iam.conformance.Value;
import dev.cloudeko.iam.conformance.condition.Decrypt;
import dev.cloudeko.iam.conformance.condition.Encrypt;
import dev.cloudeko.iam.conformance.condition.ExpectStatus;
import io.vertx.grpc.common.GrpcStatus;
import java.util.List;

@Summary("A ciphertext decrypts only with its own associated data.")
final class AssociatedData extends KeyModule {

  @Override
  protected void run() {
    preparePayments();
    for (List<String> pair : List.of(List.of("orders/1042", "orders/1043"), List.of("orders/1042", ""),
        List.of("", "orders/1042"), List.of("orders/1042", "ORDERS/1042"))) {
      call(new Encrypt(ANNE, "keys/payments", "card", pair.get(0)));
      callAndContinueOnFailure(
          new ExpectStatus(GrpcStatus.INVALID_ARGUMENT, new Decrypt(ANNE, "keys/payments", Value.CIPHERTEXT,
              pair.get(1))),
          Requirement.KEY_TAMPERING);
    }
  }
}

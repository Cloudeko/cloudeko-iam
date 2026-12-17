package dev.cloudeko.iam.conformance.condition;

import static dev.cloudeko.iam.IamFixture.ANNE;
import static dev.cloudeko.iam.IamFixture.status;
import static org.assertj.core.api.Assertions.assertThat;

import com.google.protobuf.ByteString;
import dev.cloudeko.iam.conformance.Condition;
import dev.cloudeko.iam.conformance.Environment;
import dev.cloudeko.iam.conformance.Value;
import io.vertx.grpc.common.GrpcStatus;

/**
 * Changes each byte of the ciphertext of the last encryption in turn, and checks that each such ciphertext is
 * refused.
 */
public record ExpectByteFlipRefusal(String key, String associatedData) implements Condition {

  @Override
  public void evaluate(Environment environment) {
    byte[] sealed = environment.get(Value.CIPHERTEXT).toByteArray();
    for (int index = 0; index < sealed.length; index++) {
      byte[] changed = sealed.clone();
      changed[index] ^= 1;
      assertThat(status(() -> Decrypt.call(environment, ANNE, key, ByteString.copyFrom(changed), associatedData)))
          .as("byte %d", index).isEqualTo(GrpcStatus.INVALID_ARGUMENT);
    }
  }
}

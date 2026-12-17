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
 * Adds a byte to the ciphertext of the last encryption, and checks that it is refused.
 */
public record ExpectExtensionRefusal(String key, String associatedData) implements Condition {

  @Override
  public void evaluate(Environment environment) {
    ByteString extended = environment.get(Value.CIPHERTEXT).concat(ByteString.copyFromUtf8("x"));
    assertThat(status(() -> Decrypt.call(environment, ANNE, key, extended, associatedData)))
        .isEqualTo(GrpcStatus.INVALID_ARGUMENT);
  }
}

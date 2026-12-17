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
 * Cuts the ciphertext of the last encryption short at each length, and checks that each cut is refused.
 */
public record ExpectTruncationRefusal(String key, String associatedData) implements Condition {

  @Override
  public void evaluate(Environment environment) {
    ByteString sealed = environment.get(Value.CIPHERTEXT);
    for (int length = 0; length < sealed.size(); length++) {
      ByteString cut = sealed.substring(0, length);
      assertThat(status(() -> Decrypt.call(environment, ANNE, key, cut, associatedData))).as("%d bytes", length)
          .isEqualTo(GrpcStatus.INVALID_ARGUMENT);
    }
  }
}

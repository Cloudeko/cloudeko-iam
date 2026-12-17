package dev.cloudeko.iam.conformance.condition;

import static dev.cloudeko.iam.IamFixture.ANNE;
import static dev.cloudeko.iam.IamFixture.status;
import static org.assertj.core.api.Assertions.assertThat;

import com.google.protobuf.ByteString;
import dev.cloudeko.iam.conformance.Condition;
import dev.cloudeko.iam.conformance.Environment;
import dev.cloudeko.iam.conformance.Value;
import io.vertx.grpc.common.GrpcStatus;
import java.nio.charset.StandardCharsets;

/**
 * Renames the key version that the ciphertext of the last encryption names to another version of its key, and checks
 * that it is refused.
 */
public record ExpectVersionRenameRefusal(String key, String associatedData, String from, String to)
    implements Condition {

  @Override
  public void evaluate(Environment environment) {
    byte[] renamed = environment.get(Value.CIPHERTEXT).toByteArray();
    String header = new String(renamed, 1, renamed[0], StandardCharsets.US_ASCII);
    byte[] other = header.replace(from, to).getBytes(StandardCharsets.US_ASCII);
    System.arraycopy(other, 0, renamed, 1, other.length);
    assertThat(status(() -> Decrypt.call(environment, ANNE, key, ByteString.copyFrom(renamed), associatedData)))
        .isEqualTo(GrpcStatus.INVALID_ARGUMENT);
  }
}

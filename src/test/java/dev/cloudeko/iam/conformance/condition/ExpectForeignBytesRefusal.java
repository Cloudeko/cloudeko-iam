package dev.cloudeko.iam.conformance.condition;

import static dev.cloudeko.iam.IamFixture.ANNE;
import static dev.cloudeko.iam.IamFixture.status;
import static org.assertj.core.api.Assertions.assertThat;

import com.google.protobuf.ByteString;
import dev.cloudeko.iam.conformance.Condition;
import dev.cloudeko.iam.conformance.Environment;
import io.vertx.grpc.common.GrpcStatus;
import java.util.List;

/**
 * Decrypts bytes that no key made with a key, and checks that each is refused.
 */
public record ExpectForeignBytesRefusal(String key) implements Condition {

  @Override
  public void evaluate(Environment environment) {
    for (String garbage : List.of("", "x", "\u0005payments-1", "\u00ffpayments-1abc")) {
      assertThat(status(() -> Decrypt.call(environment, ANNE, key, ByteString.copyFromUtf8(garbage), "a")))
          .as(garbage).isEqualTo(GrpcStatus.INVALID_ARGUMENT);
    }
  }
}

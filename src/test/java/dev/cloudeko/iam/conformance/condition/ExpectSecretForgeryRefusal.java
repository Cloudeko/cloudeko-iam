package dev.cloudeko.iam.conformance.condition;

import static dev.cloudeko.iam.IamFixture.status;
import static org.assertj.core.api.Assertions.assertThat;

import dev.cloudeko.iam.conformance.Condition;
import dev.cloudeko.iam.conformance.Environment;
import dev.cloudeko.iam.conformance.Value;
import io.vertx.grpc.common.GrpcStatus;

/**
 * Changes each character of the secret of the last refresh token in turn, and checks that each such token is refused.
 */
public record ExpectSecretForgeryRefusal() implements Condition {

  @Override
  public void evaluate(Environment environment) {
    String token = environment.get(Value.REFRESH_TOKEN);
    for (int index = token.indexOf('.') + 1; index < token.length(); index++) {
      String forged = token.substring(0, index) + (token.charAt(index) == 'A' ? 'B' : 'A')
          + token.substring(index + 1);
      assertThat(status(() -> Refresh.tokens(environment, forged))).as(forged)
          .isEqualTo(GrpcStatus.UNAUTHENTICATED);
    }
  }
}

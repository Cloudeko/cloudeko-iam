package dev.cloudeko.iam.conformance.condition;

import dev.cloudeko.iam.authentication.v1.Exchange;
import dev.cloudeko.iam.conformance.Condition;
import dev.cloudeko.iam.conformance.Environment;
import dev.cloudeko.iam.conformance.Value;
import io.vertx.grpc.common.GrpcStatus;

/**
 * Answers the last exchange with the code of an exchange kept aside, and checks that it is refused. Both exchanges draw
 * the same code once in a million; then there is nothing to check.
 */
public record ExpectForeignCodeRefusal(Value<Exchange> other) implements Condition {

  @Override
  public void evaluate(Environment environment) throws Exception {
    String foreign = environment.code(environment.get(other)).getCode();
    if (!foreign.equals(environment.code(environment.get(Value.EXCHANGE)).getCode())) {
      new ExpectStatus(GrpcStatus.PERMISSION_DENIED, new AnswerCodeText(foreign)).evaluate(environment);
    }
  }
}

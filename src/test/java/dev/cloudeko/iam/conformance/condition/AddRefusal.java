package dev.cloudeko.iam.conformance.condition;

import dev.cloudeko.iam.IamException;
import dev.cloudeko.iam.conformance.Condition;
import dev.cloudeko.iam.conformance.Environment;
import io.vertx.grpc.common.GrpcStatus;

/**
 * Adds an interceptor of a moment that fails each exchange with a status.
 */
public record AddRefusal(Moment moment, GrpcStatus status) implements Condition {

  @Override
  public void evaluate(Environment environment) {
    moment.add(environment.iam().service, context -> context.fail(new IamException(status,
        "The interceptor refuses the exchange.")));
  }
}

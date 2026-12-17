package dev.cloudeko.iam.conformance.condition;

import dev.cloudeko.iam.IamException;
import dev.cloudeko.iam.conformance.Condition;
import dev.cloudeko.iam.conformance.Environment;
import io.vertx.grpc.common.GrpcStatus;

/**
 * Adds an interceptor of codes that fails to send each with a status.
 */
public record AddCodeRefusal(GrpcStatus status) implements Condition {

  @Override
  public void evaluate(Environment environment) {
    environment.iam().service.addCodeInterceptor(context -> context.fail(new IamException(status,
        "The code cannot be sent.")));
  }
}

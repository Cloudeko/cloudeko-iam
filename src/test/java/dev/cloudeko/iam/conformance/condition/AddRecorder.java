package dev.cloudeko.iam.conformance.condition;

import dev.cloudeko.iam.ExchangeContext;
import dev.cloudeko.iam.conformance.Condition;
import dev.cloudeko.iam.conformance.Environment;
import dev.cloudeko.iam.conformance.Value;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/**
 * Adds an interceptor of a moment that keeps each context that it sees, and leaves them.
 */
public record AddRecorder(Moment moment) implements Condition {

  @Override
  public void evaluate(Environment environment) {
    List<ExchangeContext> contexts = new CopyOnWriteArrayList<>();
    environment.put(Value.INTERCEPTIONS, contexts);
    moment.add(environment.iam().service, context -> {
      contexts.add(context);
      context.next();
    });
  }
}

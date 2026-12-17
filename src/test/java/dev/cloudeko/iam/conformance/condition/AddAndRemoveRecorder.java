package dev.cloudeko.iam.conformance.condition;

import dev.cloudeko.iam.ExchangeContext;
import dev.cloudeko.iam.conformance.Condition;
import dev.cloudeko.iam.conformance.Environment;
import dev.cloudeko.iam.conformance.Value;
import io.vertx.core.Handler;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/**
 * Adds an interceptor of a moment that keeps each context that it sees, and removes it again.
 */
public record AddAndRemoveRecorder(Moment moment) implements Condition {

  @Override
  public void evaluate(Environment environment) {
    List<ExchangeContext> contexts = new CopyOnWriteArrayList<>();
    environment.put(Value.INTERCEPTIONS, contexts);
    Handler<ExchangeContext> recorder = context -> {
      contexts.add(context);
      context.next();
    };
    moment.add(environment.iam().service, recorder);
    moment.remove(environment.iam().service, recorder);
  }
}

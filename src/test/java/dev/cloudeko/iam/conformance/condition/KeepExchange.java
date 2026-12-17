package dev.cloudeko.iam.conformance.condition;

import dev.cloudeko.iam.authentication.v1.Exchange;
import dev.cloudeko.iam.conformance.Condition;
import dev.cloudeko.iam.conformance.Environment;
import dev.cloudeko.iam.conformance.Value;

/**
 * Keeps the last exchange aside, so that a later exchange does not replace it.
 */
public record KeepExchange(Value<Exchange> into) implements Condition {

  @Override
  public void evaluate(Environment environment) {
    environment.put(into, environment.get(Value.EXCHANGE));
  }
}

package dev.cloudeko.iam.conformance.condition;

import dev.cloudeko.iam.conformance.Condition;
import dev.cloudeko.iam.conformance.Environment;
import dev.cloudeko.iam.conformance.Value;

/**
 * Replaces the last token with a forgery of it.
 */
public record ForgeToken(TokenForgery forgery) implements Condition {

  @Override
  public void evaluate(Environment environment) {
    environment.put(Value.TOKEN, forgery.apply(environment.get(Value.TOKEN)));
  }
}

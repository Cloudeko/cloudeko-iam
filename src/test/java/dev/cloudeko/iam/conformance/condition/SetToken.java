package dev.cloudeko.iam.conformance.condition;

import dev.cloudeko.iam.conformance.Condition;
import dev.cloudeko.iam.conformance.Environment;
import dev.cloudeko.iam.conformance.Value;

/**
 * Takes a text as the last token, such as one that is not a token at all.
 */
public record SetToken(String token) implements Condition {

  @Override
  public void evaluate(Environment environment) {
    environment.put(Value.TOKEN, token);
  }
}

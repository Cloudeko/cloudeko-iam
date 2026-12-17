package dev.cloudeko.iam.conformance.condition;

import dev.cloudeko.iam.conformance.Condition;
import dev.cloudeko.iam.conformance.Environment;
import dev.cloudeko.iam.conformance.Value;

/**
 * Authenticates the access token of the last session, and leaves the principal.
 */
public record Authenticate() implements Condition {

  @Override
  public void evaluate(Environment environment) throws Exception {
    environment.put(Value.PRINCIPAL, AuthenticateToken.principal(environment, environment.get(Value.ACCESS_TOKEN)));
  }
}

package dev.cloudeko.iam.conformance.condition;

import static dev.cloudeko.iam.database.RunningDatabase.TIMEOUT;

import dev.cloudeko.iam.authentication.v1.AuthenticateRequest;
import dev.cloudeko.iam.authentication.v1.Principal;
import dev.cloudeko.iam.conformance.Condition;
import dev.cloudeko.iam.conformance.Environment;

/**
 * Asks for the principal of an access token as it is written.
 */
public record AuthenticateToken(String token) implements Condition {

  /**
   * Asks for the principal of an access token.
   */
  public static Principal principal(Environment environment, String token) throws Exception {
    return environment.iam().authentication.authenticate(AuthenticateRequest.newBuilder().setAccessToken(token)
        .build()).await(TIMEOUT);
  }

  @Override
  public void evaluate(Environment environment) throws Exception {
    principal(environment, token);
  }
}

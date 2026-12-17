package dev.cloudeko.iam.conformance.condition;

import static dev.cloudeko.iam.database.RunningDatabase.TIMEOUT;

import dev.cloudeko.iam.authentication.v1.AuthenticateRequest;
import dev.cloudeko.iam.conformance.Condition;
import dev.cloudeko.iam.conformance.Environment;

/**
 * Asks for the principal of a request that names no credential.
 */
public record AuthenticateWithoutCredential() implements Condition {

  @Override
  public void evaluate(Environment environment) throws Exception {
    environment.iam().authentication.authenticate(AuthenticateRequest.getDefaultInstance()).await(TIMEOUT);
  }
}

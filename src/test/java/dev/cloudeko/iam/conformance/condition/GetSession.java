package dev.cloudeko.iam.conformance.condition;

import static dev.cloudeko.iam.database.RunningDatabase.TIMEOUT;

import dev.cloudeko.iam.authentication.v1.GetSessionRequest;
import dev.cloudeko.iam.conformance.Condition;
import dev.cloudeko.iam.conformance.Environment;
import dev.cloudeko.iam.conformance.Value;

/**
 * Reads the last session, as a subject, and leaves what the read gave.
 */
public record GetSession(String subject) implements Condition {

  @Override
  public void evaluate(Environment environment) throws Exception {
    environment.put(Value.SESSION_READ, environment.iam().authentication.getSession(GetSessionRequest
        .newBuilder().setSubject(subject).setName(environment.get(Value.SESSION)).build()).await(TIMEOUT));
  }
}

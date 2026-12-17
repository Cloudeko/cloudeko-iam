package dev.cloudeko.iam.conformance.condition;

import static dev.cloudeko.iam.database.RunningDatabase.TIMEOUT;

import dev.cloudeko.iam.authentication.v1.EndSessionRequest;
import dev.cloudeko.iam.conformance.Condition;
import dev.cloudeko.iam.conformance.Environment;
import dev.cloudeko.iam.conformance.Value;

/**
 * Ends the last session, as a subject.
 */
public record EndSession(String subject) implements Condition {

  @Override
  public void evaluate(Environment environment) throws Exception {
    environment.iam().authentication.endSession(EndSessionRequest.newBuilder().setSubject(subject)
        .setName(environment.get(Value.SESSION)).build()).await(TIMEOUT);
  }
}

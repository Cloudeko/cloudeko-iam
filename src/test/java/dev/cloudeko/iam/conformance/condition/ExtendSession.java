package dev.cloudeko.iam.conformance.condition;

import static dev.cloudeko.iam.database.RunningDatabase.TIMEOUT;

import dev.cloudeko.iam.authentication.v1.ExtendSessionRequest;
import dev.cloudeko.iam.conformance.Condition;
import dev.cloudeko.iam.conformance.Environment;
import dev.cloudeko.iam.conformance.Value;
import java.util.Map;

/**
 * Extends the last session, as a subject, and leaves the session that the call gave.
 */
public record ExtendSession(String subject, Map<String, String> labels) implements Condition {

  @Override
  public void evaluate(Environment environment) throws Exception {
    environment.put(Value.SESSION_READ, environment.iam().authentication.extendSession(ExtendSessionRequest.newBuilder()
        .setSubject(subject).setName(environment.get(Value.SESSION)).putAllLabels(labels).build()).await(TIMEOUT));
  }
}

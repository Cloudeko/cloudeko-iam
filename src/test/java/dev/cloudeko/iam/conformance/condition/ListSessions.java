package dev.cloudeko.iam.conformance.condition;

import static dev.cloudeko.iam.database.RunningDatabase.TIMEOUT;

import dev.cloudeko.iam.authentication.v1.ListSessionsRequest;
import dev.cloudeko.iam.conformance.Condition;
import dev.cloudeko.iam.conformance.Environment;
import dev.cloudeko.iam.conformance.Value;

/**
 * Lists the sessions of an account, as a subject, and leaves them.
 */
public record ListSessions(String subject, String account) implements Condition {

  @Override
  public void evaluate(Environment environment) throws Exception {
    environment.put(Value.SESSIONS, environment.iam().authentication.listSessions(ListSessionsRequest.newBuilder()
        .setSubject(subject).setAccount(account).build()).await(TIMEOUT).getSessionsList());
  }
}

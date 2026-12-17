package dev.cloudeko.iam.conformance.condition;

import static dev.cloudeko.iam.database.RunningDatabase.TIMEOUT;

import dev.cloudeko.iam.authentication.v1.AddIdentifierRequest;
import dev.cloudeko.iam.conformance.Condition;
import dev.cloudeko.iam.conformance.Environment;
import dev.cloudeko.iam.conformance.Value;

/**
 * Adds an identifier to an account, as a subject, and leaves it. An empty kind is none.
 */
public record AddIdentifier(String subject, String account, String kind, String value) implements Condition {

  @Override
  public void evaluate(Environment environment) throws Exception {
    environment.put(Value.IDENTIFIER, environment.iam().authentication.addIdentifier(AddIdentifierRequest
        .newBuilder().setSubject(subject).setAccount(account).setKind(kind).setValue(value).build()).await(TIMEOUT));
  }
}

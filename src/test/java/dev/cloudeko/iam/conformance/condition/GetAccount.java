package dev.cloudeko.iam.conformance.condition;

import static dev.cloudeko.iam.database.RunningDatabase.TIMEOUT;

import dev.cloudeko.iam.authentication.v1.GetAccountRequest;
import dev.cloudeko.iam.conformance.Condition;
import dev.cloudeko.iam.conformance.Environment;
import dev.cloudeko.iam.conformance.Value;

/**
 * Reads an account, as a subject, and leaves it.
 */
public record GetAccount(String subject, String name) implements Condition {

  @Override
  public void evaluate(Environment environment) throws Exception {
    environment.put(Value.ACCOUNT, environment.iam().authentication.getAccount(GetAccountRequest.newBuilder()
        .setSubject(subject).setName(name).build()).await(TIMEOUT));
  }
}

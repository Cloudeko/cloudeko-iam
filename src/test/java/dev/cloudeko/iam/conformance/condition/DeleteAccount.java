package dev.cloudeko.iam.conformance.condition;

import static dev.cloudeko.iam.database.RunningDatabase.TIMEOUT;

import dev.cloudeko.iam.authentication.v1.DeleteAccountRequest;
import dev.cloudeko.iam.conformance.Condition;
import dev.cloudeko.iam.conformance.Environment;

/**
 * Deletes an account, as a subject.
 */
public record DeleteAccount(String subject, String account) implements Condition {

  @Override
  public void evaluate(Environment environment) throws Exception {
    environment.iam().authentication.deleteAccount(DeleteAccountRequest.newBuilder().setSubject(subject)
        .setName(account).build()).await(TIMEOUT);
  }
}

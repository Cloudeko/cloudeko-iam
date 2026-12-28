package dev.cloudeko.iam.conformance.condition;

import static dev.cloudeko.iam.database.RunningDatabase.TIMEOUT;

import dev.cloudeko.iam.authentication.v1.ExpirePasswordRequest;
import dev.cloudeko.iam.conformance.Condition;
import dev.cloudeko.iam.conformance.Environment;

/**
 * Makes the password of an account expire, as a subject.
 */
public record ExpirePassword(String subject, String account) implements Condition {

  @Override
  public void evaluate(Environment environment) throws Exception {
    environment.iam().authentication.expirePassword(ExpirePasswordRequest.newBuilder().setSubject(subject)
        .setAccount(account).build()).await(TIMEOUT);
  }
}

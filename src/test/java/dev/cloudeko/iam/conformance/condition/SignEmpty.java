package dev.cloudeko.iam.conformance.condition;

import static dev.cloudeko.iam.database.RunningDatabase.TIMEOUT;

import dev.cloudeko.iam.conformance.Condition;
import dev.cloudeko.iam.conformance.Environment;
import dev.cloudeko.iam.crypto.v1.SignRequest;

/**
 * Asks to sign nothing with a key, as a subject.
 */
public record SignEmpty(String subject, String key) implements Condition {

  @Override
  public void evaluate(Environment environment) throws Exception {
    environment.iam().cryptography.sign(SignRequest.newBuilder().setSubject(subject).setKey(key).build())
        .await(TIMEOUT);
  }
}

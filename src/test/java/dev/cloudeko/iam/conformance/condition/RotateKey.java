package dev.cloudeko.iam.conformance.condition;

import static dev.cloudeko.iam.database.RunningDatabase.TIMEOUT;

import dev.cloudeko.iam.conformance.Condition;
import dev.cloudeko.iam.conformance.Environment;
import dev.cloudeko.iam.conformance.Value;
import dev.cloudeko.iam.crypto.v1.RotateKeyRequest;

/**
 * Rotates a key, as a subject, and leaves it.
 */
public record RotateKey(String subject, String key) implements Condition {

  @Override
  public void evaluate(Environment environment) throws Exception {
    environment.put(Value.KEY, environment.iam().cryptography.rotateKey(RotateKeyRequest.newBuilder()
        .setSubject(subject).setName(key).build()).await(TIMEOUT));
  }
}

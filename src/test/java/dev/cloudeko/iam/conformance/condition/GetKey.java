package dev.cloudeko.iam.conformance.condition;

import static dev.cloudeko.iam.database.RunningDatabase.TIMEOUT;

import dev.cloudeko.iam.conformance.Condition;
import dev.cloudeko.iam.conformance.Environment;
import dev.cloudeko.iam.conformance.Value;
import dev.cloudeko.iam.crypto.v1.GetKeyRequest;
import dev.cloudeko.iam.crypto.v1.Key;

/**
 * Reads a key, as a subject, and keeps it.
 */
public record GetKey(String subject, String key, Value<Key> into) implements Condition {

  @Override
  public void evaluate(Environment environment) throws Exception {
    environment.put(into, environment.iam().cryptography.getKey(GetKeyRequest.newBuilder().setSubject(subject)
        .setName(key).build()).await(TIMEOUT));
  }
}

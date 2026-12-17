package dev.cloudeko.iam.conformance.condition;

import static dev.cloudeko.iam.database.RunningDatabase.TIMEOUT;

import dev.cloudeko.iam.conformance.Condition;
import dev.cloudeko.iam.conformance.Environment;
import dev.cloudeko.iam.conformance.Value;
import dev.cloudeko.iam.crypto.v1.Key;
import dev.cloudeko.iam.crypto.v1.UpdateKeyRequest;
import java.time.Duration;

/**
 * Changes the rotation period of a key kept aside, at its revision then, as a subject, and leaves the key.
 */
public record UpdateKey(String subject, Value<Key> at, Duration period) implements Condition {

  @Override
  public void evaluate(Environment environment) throws Exception {
    Key key = environment.get(at);
    environment.put(Value.KEY, environment.iam().cryptography.updateKey(UpdateKeyRequest.newBuilder()
        .setSubject(subject).setName(key.getName()).setRevision(key.getRevision()).setRotationPeriod(
            com.google.protobuf.Duration.newBuilder().setSeconds(period.toSeconds()))
        .build()).await(TIMEOUT));
  }
}

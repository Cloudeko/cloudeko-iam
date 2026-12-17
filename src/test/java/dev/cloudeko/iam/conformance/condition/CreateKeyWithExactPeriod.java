package dev.cloudeko.iam.conformance.condition;

import static dev.cloudeko.iam.IamFixture.ANNE;
import static dev.cloudeko.iam.database.RunningDatabase.TIMEOUT;

import dev.cloudeko.iam.conformance.Condition;
import dev.cloudeko.iam.conformance.Environment;
import dev.cloudeko.iam.conformance.Value;
import dev.cloudeko.iam.crypto.v1.Algorithm;
import dev.cloudeko.iam.crypto.v1.CreateKeyRequest;
import java.time.Duration;

/**
 * Creates an encryption key under a parent, as anne, with a rotation period sent to the nanosecond, and leaves it.
 */
public record CreateKeyWithExactPeriod(String parent, String id, Duration period) implements Condition {

  @Override
  public void evaluate(Environment environment) throws Exception {
    environment.put(Value.KEY, environment.iam().cryptography.createKey(CreateKeyRequest.newBuilder()
        .setSubject(ANNE).setKeyId(id).setParent(parent).setAlgorithm(Algorithm.AES256_GCM).setRotationPeriod(
            com.google.protobuf.Duration.newBuilder().setSeconds(period.getSeconds()).setNanos(period.getNano()))
        .build()).await(TIMEOUT));
  }
}

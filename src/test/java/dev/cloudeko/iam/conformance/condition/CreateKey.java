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
 * Creates a key of an algorithm under a parent, with a rotation period, as a subject, and leaves it.
 */
public record CreateKey(String subject, String parent, String id, Algorithm algorithm, Duration period)
    implements Condition {

  /**
   * Creates a key as anne, with no rotation period.
   */
  public CreateKey(String parent, String id, Algorithm algorithm) {
    this(ANNE, parent, id, algorithm, Duration.ZERO);
  }

  public CreateKey(String parent, String id, Algorithm algorithm, Duration period) {
    this(ANNE, parent, id, algorithm, period);
  }

  @Override
  public void evaluate(Environment environment) throws Exception {
    environment.put(Value.KEY, environment.iam().cryptography.createKey(CreateKeyRequest.newBuilder()
        .setSubject(subject).setKeyId(id).setParent(parent).setAlgorithm(algorithm).setRotationPeriod(
            com.google.protobuf.Duration.newBuilder().setSeconds(period.toSeconds()))
        .build()).await(TIMEOUT));
  }
}

package dev.cloudeko.iam.conformance.condition;

import static dev.cloudeko.iam.IamFixture.ANNE;
import static dev.cloudeko.iam.database.RunningDatabase.TIMEOUT;

import dev.cloudeko.iam.conformance.Condition;
import dev.cloudeko.iam.conformance.Environment;
import dev.cloudeko.iam.crypto.v1.DeleteKeyVersionRequest;

/**
 * Destroys a key version, as anne.
 */
public record DeleteKeyVersion(String version) implements Condition {

  @Override
  public void evaluate(Environment environment) throws Exception {
    environment.iam().cryptography.deleteKeyVersion(DeleteKeyVersionRequest.newBuilder().setSubject(ANNE)
        .setName(version).build()).await(TIMEOUT);
  }
}

package dev.cloudeko.iam.conformance.condition;

import static dev.cloudeko.iam.IamFixture.ANNE;
import static dev.cloudeko.iam.database.RunningDatabase.TIMEOUT;

import dev.cloudeko.iam.conformance.Condition;
import dev.cloudeko.iam.conformance.Environment;
import dev.cloudeko.iam.crypto.v1.KeyVersion;
import dev.cloudeko.iam.crypto.v1.UpdateKeyVersionRequest;

/**
 * Sets the state of a key version at its revision, as anne.
 */
public record SetVersionState(String version, long revision, KeyVersion.State state) implements Condition {

  @Override
  public void evaluate(Environment environment) throws Exception {
    environment.iam().cryptography.updateKeyVersion(UpdateKeyVersionRequest.newBuilder().setSubject(ANNE)
        .setName(version).setState(state).setRevision(revision).build()).await(TIMEOUT);
  }
}

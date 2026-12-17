package dev.cloudeko.iam.conformance.condition;

import static dev.cloudeko.iam.database.RunningDatabase.TIMEOUT;

import dev.cloudeko.iam.conformance.Condition;
import dev.cloudeko.iam.conformance.Environment;
import dev.cloudeko.iam.conformance.Value;
import dev.cloudeko.iam.crypto.v1.ListKeyVersionsRequest;
import java.util.List;

/**
 * Lists the versions of a key, as a subject, and leaves them.
 */
public record ListKeyVersions(String subject, String key) implements Condition {

  @Override
  public void evaluate(Environment environment) throws Exception {
    environment.put(Value.KEY_VERSIONS, List.copyOf(environment.iam().cryptography.listKeyVersions(
        ListKeyVersionsRequest.newBuilder().setSubject(subject).setKey(key).build()).await(TIMEOUT)
        .getVersionsList()));
  }
}

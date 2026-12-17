package dev.cloudeko.iam.conformance.condition;

import static dev.cloudeko.iam.IamFixture.ANNE;
import static dev.cloudeko.iam.database.RunningDatabase.TIMEOUT;
import static org.assertj.core.api.Assertions.assertThat;

import dev.cloudeko.iam.conformance.Condition;
import dev.cloudeko.iam.conformance.Environment;
import dev.cloudeko.iam.crypto.v1.ListKeyVersionsRequest;

/**
 * Checks that a version of a key publishes no public key.
 */
public record ExpectNoPublicKey(String key, String version) implements Condition {

  @Override
  public void evaluate(Environment environment) throws Exception {
    assertThat(environment.iam().cryptography.listKeyVersions(ListKeyVersionsRequest.newBuilder()
        .setSubject(ANNE).setKey(key).build()).await(TIMEOUT).getVersionsList()).filteredOn(candidate -> candidate
            .getName().equals(version))
        .singleElement().satisfies(found -> assertThat(found.hasPublicKey())
            .isFalse());
  }
}

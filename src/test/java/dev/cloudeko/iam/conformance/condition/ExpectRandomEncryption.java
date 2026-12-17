package dev.cloudeko.iam.conformance.condition;

import static dev.cloudeko.iam.IamFixture.ANNE;
import static org.assertj.core.api.Assertions.assertThat;

import com.google.protobuf.ByteString;
import dev.cloudeko.iam.conformance.Condition;
import dev.cloudeko.iam.conformance.Environment;
import java.nio.charset.StandardCharsets;
import java.util.HashSet;
import java.util.Set;

/**
 * Encrypts the same plaintext with a key a number of times, and checks that every ciphertext is different.
 */
public record ExpectRandomEncryption(String key, int count) implements Condition {

  @Override
  public void evaluate(Environment environment) throws Exception {
    Set<ByteString> seen = new HashSet<>();
    for (int index = 0; index < count; index++) {
      seen.add(Encrypt.call(environment, ANNE, key, "card".getBytes(StandardCharsets.UTF_8), "a").getCiphertext());
    }
    assertThat(seen).hasSize(count);
  }
}

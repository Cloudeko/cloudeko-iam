package dev.cloudeko.iam.conformance.condition;

import static dev.cloudeko.iam.database.RunningDatabase.TIMEOUT;

import com.google.protobuf.ByteString;
import dev.cloudeko.iam.conformance.Condition;
import dev.cloudeko.iam.conformance.Environment;
import dev.cloudeko.iam.conformance.Value;
import dev.cloudeko.iam.crypto.v1.Detached;
import dev.cloudeko.iam.crypto.v1.VerifyRequest;

/**
 * Verifies a signature of data with a key, and with a version of it when the version is not empty, as a subject,
 * and leaves the verdict.
 */
public record VerifyData(String subject, String key, String data, Value<ByteString> signature, String version)
    implements Condition {

  @Override
  public void evaluate(Environment environment) throws Exception {
    environment.put(Value.VERIFICATION, environment.iam().cryptography.verify(VerifyRequest.newBuilder()
        .setSubject(subject).setKey(key).setDetached(Detached.newBuilder().setData(ByteString.copyFromUtf8(data))
            .setSignature(environment.get(signature)).setKeyVersion(version))
        .build()).await(TIMEOUT));
  }
}

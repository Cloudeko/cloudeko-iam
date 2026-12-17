package dev.cloudeko.iam.conformance.condition;

import static dev.cloudeko.iam.database.RunningDatabase.TIMEOUT;

import com.google.protobuf.ByteString;
import dev.cloudeko.iam.conformance.Condition;
import dev.cloudeko.iam.conformance.Environment;
import dev.cloudeko.iam.conformance.Value;
import dev.cloudeko.iam.crypto.v1.SignRequest;

/**
 * Signs data with a key, as a subject, and keeps the signature.
 */
public record SignData(String subject, String key, String data, Value<ByteString> into) implements Condition {

  @Override
  public void evaluate(Environment environment) throws Exception {
    environment.put(into, environment.iam().cryptography.sign(SignRequest.newBuilder().setSubject(subject)
        .setKey(key).setData(ByteString.copyFromUtf8(data)).build()).await(TIMEOUT).getSignature());
  }
}

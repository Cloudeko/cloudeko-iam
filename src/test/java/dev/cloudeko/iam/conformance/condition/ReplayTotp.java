package dev.cloudeko.iam.conformance.condition;

import dev.cloudeko.iam.authentication.v1.TotpAnswer;
import dev.cloudeko.iam.conformance.Condition;
import dev.cloudeko.iam.conformance.Environment;
import dev.cloudeko.iam.conformance.Value;

public record ReplayTotp(Value<byte[]> secret, long offset) implements Condition {

  @Override
  public void evaluate(Environment environment) throws Exception {
    long step = environment.get(Value.TOTP_STEP) + offset;
    environment.answer(TotpAnswer.newBuilder().setCode(AnswerTotp.code(environment.get(secret), step)).build());
  }
}

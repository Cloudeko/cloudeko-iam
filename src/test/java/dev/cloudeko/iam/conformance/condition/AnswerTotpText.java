package dev.cloudeko.iam.conformance.condition;

import dev.cloudeko.iam.authentication.v1.TotpAnswer;
import dev.cloudeko.iam.conformance.Condition;
import dev.cloudeko.iam.conformance.Environment;

/**
 * Answers the last exchange with a TOTP code as it is written.
 */
public record AnswerTotpText(String code) implements Condition {

  @Override
  public void evaluate(Environment environment) throws Exception {
    environment.answer(TotpAnswer.newBuilder().setCode(code).build());
  }
}

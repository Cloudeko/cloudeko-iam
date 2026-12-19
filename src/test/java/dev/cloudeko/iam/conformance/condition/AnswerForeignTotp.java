package dev.cloudeko.iam.conformance.condition;

import dev.cloudeko.iam.authentication.v1.TotpAnswer;
import dev.cloudeko.iam.conformance.Condition;
import dev.cloudeko.iam.conformance.Environment;

/**
 * Answers the last exchange with the current TOTP code of a secret that no account has.
 */
public record AnswerForeignTotp() implements Condition {

  private static final int SECRET_BYTES = 20;

  @Override
  public void evaluate(Environment environment) throws Exception {
    environment
        .answer(TotpAnswer.newBuilder().setCode(AnswerTotp.code(new byte[SECRET_BYTES], AnswerTotp.currentStep())).build());
  }
}

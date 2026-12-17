package dev.cloudeko.iam.conformance.condition;

import dev.cloudeko.iam.authentication.v1.RecoveryCodeAnswer;
import dev.cloudeko.iam.conformance.Condition;
import dev.cloudeko.iam.conformance.Environment;

/**
 * Answers the last exchange with a recovery code as it is written.
 */
public record AnswerRecoveryCodeText(String code) implements Condition {

  @Override
  public void evaluate(Environment environment) throws Exception {
    environment.answer(RecoveryCodeAnswer.newBuilder().setCode(code).build());
  }
}

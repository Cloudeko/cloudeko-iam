package dev.cloudeko.iam.conformance.condition;

import dev.cloudeko.iam.authentication.v1.CodeAnswer;
import dev.cloudeko.iam.conformance.Condition;
import dev.cloudeko.iam.conformance.Environment;

/**
 * Answers the last exchange with a code as it is written.
 */
public record AnswerCodeText(String code) implements Condition {

  @Override
  public void evaluate(Environment environment) throws Exception {
    environment.answer(CodeAnswer.newBuilder().setCode(code).build());
  }
}

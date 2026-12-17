package dev.cloudeko.iam.conformance.condition;

import dev.cloudeko.iam.authentication.v1.CodeAnswer;
import dev.cloudeko.iam.conformance.Condition;
import dev.cloudeko.iam.conformance.Environment;
import dev.cloudeko.iam.conformance.Value;

/**
 * Answers the last exchange with a code next to the one that Cloudeko IAM sent for it.
 */
public record AnswerWrongCode() implements Condition {

  private static final int BOUND = 1_000_000;

  @Override
  public void evaluate(Environment environment) throws Exception {
    int sent = Integer.parseInt(environment.code(environment.get(Value.EXCHANGE)).getCode());
    environment.answer(CodeAnswer.newBuilder().setCode(String.format("%06d", (sent + 1) % BOUND)).build());
  }
}

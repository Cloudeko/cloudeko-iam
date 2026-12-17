package dev.cloudeko.iam.conformance.condition;

import dev.cloudeko.iam.authentication.v1.CodeAnswer;
import dev.cloudeko.iam.conformance.Condition;
import dev.cloudeko.iam.conformance.Environment;
import dev.cloudeko.iam.conformance.Value;

/**
 * Answers the last exchange with the code that Cloudeko IAM sent for it.
 */
public record AnswerCode() implements Condition {

  @Override
  public void evaluate(Environment environment) throws Exception {
    environment.answer(CodeAnswer.newBuilder().setCode(environment.code(environment.get(Value.EXCHANGE)).getCode())
        .build());
  }
}

package dev.cloudeko.iam.conformance.condition;

import dev.cloudeko.iam.authentication.v1.RecoveryCodeAnswer;
import dev.cloudeko.iam.conformance.Condition;
import dev.cloudeko.iam.conformance.Environment;
import dev.cloudeko.iam.conformance.Value;
import java.util.List;

/**
 * Answers the last exchange with a recovery code of an enrolment.
 */
public record AnswerRecoveryCode(Value<List<String>> codes, int index) implements Condition {

  @Override
  public void evaluate(Environment environment) throws Exception {
    environment.answer(RecoveryCodeAnswer.newBuilder().setCode(environment.get(codes).get(index)).build());
  }
}

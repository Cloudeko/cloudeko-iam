package dev.cloudeko.iam.conformance.condition;

import dev.cloudeko.iam.authentication.v1.PasswordAnswer;
import dev.cloudeko.iam.conformance.Condition;
import dev.cloudeko.iam.conformance.Environment;

/**
 * Answers the last exchange with a password.
 */
public record AnswerPassword(String password) implements Condition {

  @Override
  public void evaluate(Environment environment) throws Exception {
    environment.answer(PasswordAnswer.newBuilder().setPassword(password).build());
  }
}

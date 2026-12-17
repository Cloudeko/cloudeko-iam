package dev.cloudeko.iam.conformance.condition;

import com.google.protobuf.Any;
import dev.cloudeko.iam.authentication.v1.ContinueExchangeRequest;
import dev.cloudeko.iam.authentication.v1.Exchange;
import dev.cloudeko.iam.authentication.v1.PasswordAnswer;
import dev.cloudeko.iam.conformance.Condition;
import dev.cloudeko.iam.conformance.Environment;
import dev.cloudeko.iam.conformance.Value;
import java.util.UUID;

/**
 * Answers the last exchange as it started with a password, at its revision then, later by a number of revisions.
 */
public record AnswerAtRevision(long later, String password) implements Condition {

  @Override
  public void evaluate(Environment environment) throws Exception {
    Exchange start = environment.get(Value.EXCHANGE_START);
    environment.continueExchange(ContinueExchangeRequest.newBuilder().setExchange(start.getName())
        .setRevision(start.getRevision() + later).setRequestId(UUID.randomUUID().toString())
        .setAnswer(Any.pack(PasswordAnswer.newBuilder().setPassword(password).build())).build());
  }
}

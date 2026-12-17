package dev.cloudeko.iam.conformance.condition;

import com.google.protobuf.Any;
import dev.cloudeko.iam.authentication.v1.ContinueExchangeRequest;
import dev.cloudeko.iam.authentication.v1.PasswordAnswer;
import dev.cloudeko.iam.conformance.Condition;
import dev.cloudeko.iam.conformance.Environment;
import java.util.UUID;

/**
 * Answers the exchange of a name, which may be no exchange's, with a password, at revision 1.
 */
public record AnswerExchangeByName(String exchange, String password) implements Condition {

  @Override
  public void evaluate(Environment environment) throws Exception {
    environment.continueExchange(ContinueExchangeRequest.newBuilder().setExchange(exchange).setRevision(1)
        .setRequestId(UUID.randomUUID().toString()).setAnswer(Any.pack(PasswordAnswer.newBuilder()
            .setPassword(password).build()))
        .build());
  }
}

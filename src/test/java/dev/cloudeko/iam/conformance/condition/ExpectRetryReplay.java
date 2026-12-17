package dev.cloudeko.iam.conformance.condition;

import static org.assertj.core.api.Assertions.assertThat;

import com.google.protobuf.Any;
import dev.cloudeko.iam.authentication.v1.ContinueExchangeRequest;
import dev.cloudeko.iam.authentication.v1.Exchange;
import dev.cloudeko.iam.authentication.v1.PasswordAnswer;
import dev.cloudeko.iam.conformance.Condition;
import dev.cloudeko.iam.conformance.Environment;
import dev.cloudeko.iam.conformance.Value;
import java.util.UUID;

/**
 * Answers the last exchange with a password twice, with the same request id, and checks that the second gets the
 * response of the first.
 */
public record ExpectRetryReplay(String password) implements Condition {

  @Override
  public void evaluate(Environment environment) throws Exception {
    Exchange exchange = environment.get(Value.EXCHANGE);
    ContinueExchangeRequest request = ContinueExchangeRequest.newBuilder().setExchange(exchange.getName())
        .setRevision(exchange.getRevision()).setRequestId(UUID.randomUUID().toString()).setAnswer(Any.pack(
            PasswordAnswer.newBuilder().setPassword(password).build()))
        .build();
    Exchange first = environment.continueExchange(request);
    assertThat(environment.continueExchange(request)).isEqualTo(first);
  }
}

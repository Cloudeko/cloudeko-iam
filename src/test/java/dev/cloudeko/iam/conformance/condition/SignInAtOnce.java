package dev.cloudeko.iam.conformance.condition;

import static dev.cloudeko.iam.database.RunningDatabase.TIMEOUT;
import static org.assertj.core.api.Assertions.assertThat;

import com.google.protobuf.Any;
import dev.cloudeko.iam.authentication.v1.ContinueExchangeRequest;
import dev.cloudeko.iam.authentication.v1.Exchange;
import dev.cloudeko.iam.authentication.v1.PasswordAnswer;
import dev.cloudeko.iam.authentication.v1.StartExchangeRequest;
import dev.cloudeko.iam.conformance.Condition;
import dev.cloudeko.iam.conformance.Environment;
import io.vertx.core.Future;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/**
 * Signs in with an email address and a password several times at once, each through an exchange of its own, and checks
 * that every one issues a session.
 */
public record SignInAtOnce(String email, String password, int count) implements Condition {

  @Override
  public void evaluate(Environment environment) throws Exception {
    List<Exchange> exchanges = new ArrayList<>();
    for (int index = 0; index < count; index++) {
      exchanges.add(environment.iam().authentication.startExchange(StartExchangeRequest.newBuilder()
          .setDefinition("sign-in").setIdentifierKind("email").setIdentifier(email).build()).await(TIMEOUT));
    }
    List<Future<Exchange>> answers = exchanges.stream().map(exchange -> environment.iam().authentication
        .continueExchange(ContinueExchangeRequest.newBuilder().setExchange(exchange.getName())
            .setRevision(exchange.getRevision()).setRequestId(UUID.randomUUID().toString())
            .setAnswer(Any.pack(PasswordAnswer.newBuilder().setPassword(password).build())).build()))
        .toList();
    Future.join(answers).await(Duration.ofSeconds(30));
    assertThat(answers).allSatisfy(answer -> assertThat(answer.result().getResult().getIssuedCount()).isEqualTo(1));
  }
}

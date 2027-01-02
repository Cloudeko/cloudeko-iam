package dev.cloudeko.iam.conformance.condition;

import static dev.cloudeko.iam.database.RunningDatabase.TIMEOUT;

import com.google.protobuf.Any;
import dev.cloudeko.iam.authentication.v1.ContinueExchangeRequest;
import dev.cloudeko.iam.authentication.v1.Exchange;
import dev.cloudeko.iam.authentication.v1.PasswordAnswer;
import dev.cloudeko.iam.authentication.v1.StartExchangeRequest;
import dev.cloudeko.iam.authentication.v1.TokenSet;
import dev.cloudeko.iam.conformance.Condition;
import dev.cloudeko.iam.conformance.Environment;
import java.util.Map;
import java.util.UUID;

/**
 * Signs in with an email address and a password, and leaves the tokens of the session and its name.
 */
public record SignIn(String email, String password, Map<String, String> labels) implements Condition {

  public SignIn(String email, String password) {
    this(email, password, Map.of());
  }

  /**
   * Signs in with an email address and a password, through the exchange sign-in.
   *
   * @return the tokens that the exchange issued
   */
  public static TokenSet tokens(Environment environment, String email, String password) throws Exception {
    return new SignIn(email, password).tokens(environment);
  }

  private TokenSet tokens(Environment environment) throws Exception {
    Exchange exchange = environment.iam().authentication
        .startExchange(StartExchangeRequest.newBuilder().setDefinition("sign-in")
            .setIdentifierKind("email").setIdentifier(email).build())
        .await(TIMEOUT);
    Exchange done = environment.iam().authentication.continueExchange(ContinueExchangeRequest.newBuilder()
        .setExchange(exchange.getName()).setRevision(exchange.getRevision()).setRequestId(UUID.randomUUID().toString())
        .setAnswer(Any.pack(PasswordAnswer.newBuilder().setPassword(password).build())).putAllSessionLabels(labels)
        .build()).await(TIMEOUT);
    return done.getResult().getIssued(0).unpack(TokenSet.class);
  }

  @Override
  public void evaluate(Environment environment) throws Exception {
    Refresh.keep(environment, tokens(environment));
  }
}

package dev.cloudeko.iam.conformance.condition;

import static dev.cloudeko.iam.database.RunningDatabase.TIMEOUT;

import dev.cloudeko.iam.IamFixture;
import dev.cloudeko.iam.authentication.v1.RefreshSessionRequest;
import dev.cloudeko.iam.authentication.v1.TokenSet;
import dev.cloudeko.iam.conformance.Condition;
import dev.cloudeko.iam.conformance.Environment;
import dev.cloudeko.iam.conformance.Value;
import java.util.Map;

/**
 * Trades the refresh token of the last session for new tokens, and leaves them, with the refresh token that it traded.
 */
public record Refresh(Map<String, String> labels) implements Condition {

  public Refresh() {
    this(Map.of());
  }

  /**
   * Trades a refresh token for new tokens.
   */
  public static TokenSet tokens(Environment environment, String refreshToken) throws Exception {
    return new Refresh().tokens(environment.iam(), refreshToken);
  }

  private TokenSet tokens(IamFixture iam, String refreshToken) throws Exception {
    return iam.authentication.refreshSession(RefreshSessionRequest.newBuilder().setRefreshToken(refreshToken)
        .putAllLabels(labels).build()).await(TIMEOUT);
  }

  /**
   * Leaves the tokens of a session, and the name of the session.
   */
  public static void keep(Environment environment, TokenSet tokens) {
    environment.put(Value.ACCESS_TOKEN, tokens.getAccessToken());
    environment.put(Value.REFRESH_TOKEN, tokens.getRefreshToken());
    environment.put(Value.SESSION, tokens.getSession());
  }

  @Override
  public void evaluate(Environment environment) throws Exception {
    String spent = environment.get(Value.REFRESH_TOKEN);
    TokenSet tokens = tokens(environment.iam(), spent);
    environment.put(Value.SPENT_REFRESH_TOKEN, spent);
    keep(environment, tokens);
  }
}

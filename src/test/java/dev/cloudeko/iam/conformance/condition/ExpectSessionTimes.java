package dev.cloudeko.iam.conformance.condition;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.within;

import com.google.protobuf.Timestamp;
import dev.cloudeko.iam.authentication.v1.Session;
import dev.cloudeko.iam.conformance.Condition;
import dev.cloudeko.iam.conformance.Environment;
import dev.cloudeko.iam.conformance.Value;
import java.time.Duration;
import java.time.Instant;

/**
 * Checks how long ago the last session read began and was refreshed, and in how long it idles out.
 */
public record ExpectSessionTimes(Duration sinceSignIn, Duration sinceRefresh, Duration untilIdle) implements Condition {

  private static final long CLOCK_SECONDS = 120;

  @Override
  public void evaluate(Environment environment) {
    Session session = environment.get(Value.SESSION_READ);
    check("sign-in", session.getCreateTime(), Instant.now().minus(sinceSignIn));
    check("refresh", session.getRefreshTime(), Instant.now().minus(sinceRefresh));
    check("idle expiry", session.getIdleExpireTime(), Instant.now().plus(untilIdle));
  }

  private void check(String name, Timestamp time, Instant expected) {
    assertThat(time.getSeconds()).as(name).isCloseTo(expected.getEpochSecond(), within(CLOCK_SECONDS));
  }
}

package dev.cloudeko.iam.conformance.condition;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.within;

import dev.cloudeko.iam.authentication.v1.Principal;
import dev.cloudeko.iam.conformance.Condition;
import dev.cloudeko.iam.conformance.Environment;
import dev.cloudeko.iam.conformance.Value;
import java.time.Duration;
import java.time.Instant;

/**
 * Checks that the last principal is of a subject and an account, with the last session, which expires after a
 * lifetime from about now.
 */
public record ExpectPrincipal(String subject, String account, Duration lifetime) implements Condition {

  private static final long CLOCK_SECONDS = 120;

  @Override
  public void evaluate(Environment environment) {
    Principal principal = environment.get(Value.PRINCIPAL);
    assertThat(principal.getSubject()).as("subject").isEqualTo(subject);
    assertThat(principal.getAccount()).as("account").isEqualTo(account);
    assertThat(principal.getSession()).as("session").isEqualTo(environment.get(Value.SESSION));
    assertThat(principal.getExpireTime().getSeconds()).as("expiry").isCloseTo(Instant.now().plus(lifetime)
        .getEpochSecond(), within(CLOCK_SECONDS));
    assertThat(principal.getSignInTime().getSeconds()).as("sign-in").isCloseTo(Instant.now().getEpochSecond(), within(
        CLOCK_SECONDS));
  }
}

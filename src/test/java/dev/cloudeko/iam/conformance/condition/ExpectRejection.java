package dev.cloudeko.iam.conformance.condition;

import static org.assertj.core.api.Assertions.assertThat;

import dev.cloudeko.iam.conformance.Condition;
import dev.cloudeko.iam.conformance.Environment;
import dev.cloudeko.iam.conformance.Value;
import dev.cloudeko.iam.crypto.v1.Rejected;
import dev.cloudeko.iam.crypto.v1.VerifyResponse;
import java.util.Set;

/**
 * Checks that the last verification rejected, for a reason, or for one of a few.
 */
public record ExpectRejection(Set<Rejected.Reason> reasons) implements Condition {

  public ExpectRejection(Rejected.Reason reason) {
    this(Set.of(reason));
  }

  @Override
  public void evaluate(Environment environment) {
    VerifyResponse verdict = environment.get(Value.VERIFICATION);
    assertThat(verdict.hasVerified()).as("verified").isFalse();
    assertThat(reasons).as("the reason").contains(verdict.getRejected().getReason());
  }
}

package dev.cloudeko.iam.conformance.condition;

import static org.assertj.core.api.Assertions.assertThat;

import dev.cloudeko.iam.authentication.v1.Session;
import dev.cloudeko.iam.conformance.Condition;
import dev.cloudeko.iam.conformance.Environment;
import dev.cloudeko.iam.conformance.Value;
import java.util.List;

/**
 * Checks that the last list gave the sessions with these values of a label, in this order.
 */
public record ExpectSessions(String label, List<String> values) implements Condition {

  @Override
  public void evaluate(Environment environment) {
    assertThat(environment.get(Value.SESSIONS)).extracting(Session::getLabelsMap)
        .extracting(labels -> labels.get(label)).containsExactlyElementsOf(values);
  }
}

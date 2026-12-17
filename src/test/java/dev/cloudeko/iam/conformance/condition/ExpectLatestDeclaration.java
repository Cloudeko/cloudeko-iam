package dev.cloudeko.iam.conformance.condition;

import static dev.cloudeko.iam.database.RunningDatabase.TIMEOUT;
import static org.assertj.core.api.Assertions.assertThat;

import dev.cloudeko.iam.conformance.Condition;
import dev.cloudeko.iam.conformance.Environment;
import dev.cloudeko.iam.conformance.Value;
import dev.cloudeko.iam.schema.v1.ReadDeclarationRequest;

/**
 * Reads the latest declaration, and checks that it is the last one written, or, when nothing was to change it, the
 * last one read.
 */
public record ExpectLatestDeclaration(boolean changed) implements Condition {

  @Override
  public void evaluate(Environment environment) throws Exception {
    String latest = environment.iam().schema.readDeclaration(ReadDeclarationRequest.getDefaultInstance())
        .await(TIMEOUT).getId();
    String before = environment.get(Value.DECLARATION).getId();
    if (changed) {
      assertThat(latest).isEqualTo(environment.get(Value.DECLARATION_ID)).isNotEqualTo(before);
    } else {
      assertThat(latest).isEqualTo(before);
    }
  }
}

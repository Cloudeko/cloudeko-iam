package dev.cloudeko.iam.conformance.condition;

import static dev.cloudeko.iam.database.RunningDatabase.TIMEOUT;
import static org.assertj.core.api.Assertions.assertThat;

import dev.cloudeko.iam.Acme;
import dev.cloudeko.iam.conformance.Condition;
import dev.cloudeko.iam.conformance.Environment;
import dev.cloudeko.iam.conformance.Value;
import dev.cloudeko.iam.schema.v1.ReadDeclarationRequest;
import dev.cloudeko.iam.schema.v1.ReadDeclarationResponse;

/**
 * Reads the last declaration read again by its id, and checks that it is the Acme declaration as it was written, with
 * its time.
 */
public record ExpectEarlierDeclaration() implements Condition {

  @Override
  public void evaluate(Environment environment) throws Exception {
    ReadDeclarationResponse first = environment.get(Value.DECLARATION);
    ReadDeclarationResponse again = environment.iam().schema.readDeclaration(ReadDeclarationRequest.newBuilder()
        .setId(first.getId()).build()).await(TIMEOUT);
    assertThat(again.getDeclaration()).as("declaration").isEqualTo(Acme.declaration());
    assertThat(again.getCreateTime()).as("time").isEqualTo(first.getCreateTime());
  }
}

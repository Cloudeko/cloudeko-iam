package dev.cloudeko.iam.conformance.condition;

import static dev.cloudeko.iam.database.RunningDatabase.TIMEOUT;

import dev.cloudeko.iam.Acme;
import dev.cloudeko.iam.conformance.Condition;
import dev.cloudeko.iam.conformance.Environment;
import dev.cloudeko.iam.conformance.Value;
import dev.cloudeko.iam.schema.v1.WriteDeclarationRequest;

/**
 * Writes the Acme declaration with a change of a type, and leaves its id.
 */
public record WriteTypeChange(TypeChange change) implements Condition {

  @Override
  public void evaluate(Environment environment) throws Exception {
    environment.put(Value.DECLARATION_ID, environment.iam().schema.writeDeclaration(WriteDeclarationRequest
        .newBuilder().setDeclaration(change.apply(Acme.declaration())).build()).await(TIMEOUT).getId());
  }
}

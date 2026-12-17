package dev.cloudeko.iam.conformance.condition;

import static dev.cloudeko.iam.database.RunningDatabase.TIMEOUT;

import dev.cloudeko.iam.conformance.Condition;
import dev.cloudeko.iam.conformance.Environment;
import dev.cloudeko.iam.conformance.Value;
import dev.cloudeko.iam.schema.v1.ReadDeclarationRequest;

/**
 * Reads the declaration of an id, or the latest for an empty one, and leaves it.
 */
public record ReadDeclaration(String id) implements Condition {

  @Override
  public void evaluate(Environment environment) throws Exception {
    environment.put(Value.DECLARATION, environment.iam().schema.readDeclaration(ReadDeclarationRequest
        .newBuilder().setId(id).build()).await(TIMEOUT));
  }
}

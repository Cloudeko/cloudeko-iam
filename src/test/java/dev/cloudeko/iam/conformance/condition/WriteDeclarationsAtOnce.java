package dev.cloudeko.iam.conformance.condition;

import static dev.cloudeko.iam.database.RunningDatabase.TIMEOUT;

import dev.cloudeko.iam.Acme;
import dev.cloudeko.iam.conformance.Condition;
import dev.cloudeko.iam.conformance.Environment;
import dev.cloudeko.iam.schema.v1.WriteDeclarationRequest;
import dev.cloudeko.iam.schema.v1.WriteDeclarationResponse;
import io.vertx.core.Future;
import java.util.ArrayList;
import java.util.List;

/**
 * Writes the Acme declaration a number of times at once, each without waiting for the others, and waits until every
 * write succeeds.
 */
public record WriteDeclarationsAtOnce(int count) implements Condition {

  @Override
  public void evaluate(Environment environment) throws Exception {
    WriteDeclarationRequest request = WriteDeclarationRequest.newBuilder().setDeclaration(Acme.declaration()).build();
    List<Future<WriteDeclarationResponse>> writes = new ArrayList<>();
    for (int index = 0; index < count; index++) {
      writes.add(environment.iam().schema.writeDeclaration(request));
    }
    Future.all(writes).await(TIMEOUT);
  }
}

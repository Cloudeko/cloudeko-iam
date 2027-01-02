package dev.cloudeko.iam.conformance.condition;

import static dev.cloudeko.iam.database.RunningDatabase.TIMEOUT;

import dev.cloudeko.iam.conformance.Condition;
import dev.cloudeko.iam.conformance.Environment;
import dev.cloudeko.iam.conformance.Value;
import dev.cloudeko.openfga.openfga.v1.GetStoreRequest;

/**
 * Reads the last store of grants that a declaration wrote its model to.
 */
public record ReadStore() implements Condition {

  @Override
  public void evaluate(Environment environment) throws Exception {
    environment.iam().openFga.getStore(GetStoreRequest.newBuilder().setStoreId(environment.get(Value.STORE_ID)).build())
        .await(TIMEOUT);
  }
}

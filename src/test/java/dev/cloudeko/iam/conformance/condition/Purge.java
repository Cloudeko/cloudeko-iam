package dev.cloudeko.iam.conformance.condition;

import static dev.cloudeko.iam.database.RunningDatabase.TIMEOUT;

import dev.cloudeko.iam.conformance.Condition;
import dev.cloudeko.iam.conformance.Environment;
import dev.cloudeko.iam.conformance.Value;

/**
 * Purges what ended, and leaves how many rows the purge deleted.
 */
public record Purge() implements Condition {

  @Override
  public void evaluate(Environment environment) throws Exception {
    environment.put(Value.PURGE_COUNT, environment.iam().service.purge().await(TIMEOUT));
  }
}

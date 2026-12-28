package dev.cloudeko.iam.conformance.condition;

import dev.cloudeko.iam.conformance.Condition;
import dev.cloudeko.iam.conformance.Environment;

/**
 * Writes a hash over that of the password of an account, as if it was made under other options.
 *
 * @param encoded the hash, as a PHC string
 */
public record StorePasswordHash(String account, String encoded) implements Condition {

  @Override
  public void evaluate(Environment environment) throws Exception {
    environment.iam().storePasswordHash(account, encoded);
  }
}

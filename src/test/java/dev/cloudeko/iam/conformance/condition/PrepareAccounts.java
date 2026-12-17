package dev.cloudeko.iam.conformance.condition;

import static dev.cloudeko.iam.IamFixture.ANNE;

import dev.cloudeko.iam.conformance.Condition;
import dev.cloudeko.iam.conformance.Environment;
import dev.cloudeko.iam.crypto.v1.Algorithm;

/**
 * Creates the organization and the two keys that accounts need: the MAC key of sessions and codes, and the
 * encryption key of factor secrets.
 */
public record PrepareAccounts() implements Condition {

  @Override
  public void evaluate(Environment environment) throws Exception {
    new CreateObject(ANNE, "acme.dev/Organization:organizations/acme", "").evaluate(environment);
    new CreateKey("acme.dev/Organization:organizations/acme", "sessions", Algorithm.HMAC_SHA256).evaluate(environment);
    new CreateKey("acme.dev/Organization:organizations/acme", "factors", Algorithm.AES256_GCM).evaluate(environment);
    new CreateKey("acme.dev/Organization:organizations/acme", "access", Algorithm.ES256).evaluate(environment);
  }
}

package dev.cloudeko.iam.conformance;

import static dev.cloudeko.iam.IamFixture.ANNE;

import dev.cloudeko.iam.conformance.condition.CreateKey;
import dev.cloudeko.iam.conformance.condition.CreateObject;
import dev.cloudeko.iam.crypto.v1.Algorithm;

/**
 * A scenario of keys, which starts with anne's organization acme.
 */
public abstract class KeyModule extends ConformanceModule {

  /**
   * Makes acme known, as anne.
   */
  protected final void prepareOrganization() {
    call(new CreateObject(ANNE, "acme.dev/Organization:organizations/acme", ""));
  }

  /**
   * Makes acme known, with the encryption key payments under it.
   */
  protected final void preparePayments() {
    prepareOrganization();
    call(new CreateKey("acme.dev/Organization:organizations/acme", "payments", Algorithm.AES256_GCM));
  }

  /**
   * Makes acme known, with the signing key oauth under it.
   */
  protected final void prepareOauth() {
    prepareOrganization();
    call(new CreateKey("acme.dev/Organization:organizations/acme", "oauth", Algorithm.ES256));
  }
}

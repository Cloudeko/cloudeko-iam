package dev.cloudeko.iam.conformance.encryption;

import dev.cloudeko.iam.conformance.KeyModule;
import dev.cloudeko.iam.conformance.Requirement;
import dev.cloudeko.iam.conformance.Summary;
import dev.cloudeko.iam.conformance.condition.ExpectForeignBytesRefusal;

@Summary("Bytes that no key made are refused.")
final class ForeignByteRefusal extends KeyModule {

  @Override
  protected void run() {
    preparePayments();
    callAndStopOnFailure(new ExpectForeignBytesRefusal("keys/payments"), Requirement.KEY_TAMPERING);
  }
}

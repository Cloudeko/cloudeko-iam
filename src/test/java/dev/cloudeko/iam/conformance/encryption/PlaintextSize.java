package dev.cloudeko.iam.conformance.encryption;

import dev.cloudeko.iam.conformance.KeyModule;
import dev.cloudeko.iam.conformance.Requirement;
import dev.cloudeko.iam.conformance.Summary;
import dev.cloudeko.iam.conformance.condition.ExpectRoundTrips;

@Summary("Empty, binary and large plaintexts survive the round trip.")
final class PlaintextSize extends KeyModule {

  @Override
  protected void run() {
    preparePayments();
    callAndStopOnFailure(new ExpectRoundTrips("keys/payments"), Requirement.KEY_ENCRYPTION);
  }
}

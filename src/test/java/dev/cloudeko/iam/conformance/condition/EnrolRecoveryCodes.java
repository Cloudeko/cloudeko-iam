package dev.cloudeko.iam.conformance.condition;

import dev.cloudeko.iam.authentication.v1.Exchange;
import dev.cloudeko.iam.authentication.v1.RecoveryCodes;
import dev.cloudeko.iam.authentication.v1.StartExchangeRequest;
import dev.cloudeko.iam.conformance.Condition;
import dev.cloudeko.iam.conformance.Environment;
import dev.cloudeko.iam.conformance.Value;
import java.util.List;

/**
 * Enrols recovery codes for a subject, and keeps them.
 */
public record EnrolRecoveryCodes(String subject, Value<List<String>> into) implements Condition {

  @Override
  public void evaluate(Environment environment) throws Exception {
    Exchange done = environment.start(StartExchangeRequest.newBuilder().setSubject(subject)
        .setDefinition("enrol-recovery-codes").build());
    environment.put(into, List.copyOf(done.getResult().getIssued(0).unpack(RecoveryCodes.class).getCodesList()));
  }
}

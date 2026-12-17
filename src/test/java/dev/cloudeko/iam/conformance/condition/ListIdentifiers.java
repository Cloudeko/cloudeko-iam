package dev.cloudeko.iam.conformance.condition;

import static dev.cloudeko.iam.database.RunningDatabase.TIMEOUT;

import dev.cloudeko.iam.authentication.v1.ListIdentifiersRequest;
import dev.cloudeko.iam.conformance.Condition;
import dev.cloudeko.iam.conformance.Environment;
import dev.cloudeko.iam.conformance.Value;
import java.util.List;

/**
 * Lists the identifiers of an account, as a subject, and leaves them.
 */
public record ListIdentifiers(String subject, String account) implements Condition {

  @Override
  public void evaluate(Environment environment) throws Exception {
    environment.put(Value.IDENTIFIERS, List.copyOf(environment.iam().authentication.listIdentifiers(
        ListIdentifiersRequest.newBuilder().setSubject(subject).setAccount(account).build()).await(TIMEOUT)
        .getIdentifiersList()));
  }
}

package dev.cloudeko.iam.conformance.condition;

import static dev.cloudeko.iam.database.RunningDatabase.TIMEOUT;

import dev.cloudeko.iam.authentication.v1.ListFactorsRequest;
import dev.cloudeko.iam.conformance.Condition;
import dev.cloudeko.iam.conformance.Environment;

/**
 * Lists the factors of an account, as a subject.
 */
public record ListFactors(String subject, String account) implements Condition {

  @Override
  public void evaluate(Environment environment) throws Exception {
    environment.iam().authentication.listFactors(ListFactorsRequest.newBuilder().setSubject(subject)
        .setAccount(account).build()).await(TIMEOUT);
  }
}

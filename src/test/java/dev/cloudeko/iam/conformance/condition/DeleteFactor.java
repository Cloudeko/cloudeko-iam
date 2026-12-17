package dev.cloudeko.iam.conformance.condition;

import static dev.cloudeko.iam.database.RunningDatabase.TIMEOUT;

import dev.cloudeko.iam.authentication.v1.DeleteFactorRequest;
import dev.cloudeko.iam.authentication.v1.Factor;
import dev.cloudeko.iam.authentication.v1.ListFactorsRequest;
import dev.cloudeko.iam.conformance.Condition;
import dev.cloudeko.iam.conformance.Environment;

/**
 * Lists the factors of an account as the account, and removes its factor of a kind as a subject.
 */
public record DeleteFactor(String account, String subject, Factor.Kind kind) implements Condition {

  @Override
  public void evaluate(Environment environment) throws Exception {
    String owner = "iam.cloudeko.dev/Account:" + account;
    Factor factor = environment.iam().authentication.listFactors(ListFactorsRequest.newBuilder().setSubject(owner)
        .setAccount(account).build()).await(TIMEOUT).getFactorsList().stream()
        .filter(found -> found.getKind() == kind).findFirst()
        .orElseThrow(() -> new AssertionError("The account " + account + " has no factor " + kind));
    environment.iam().authentication.deleteFactor(DeleteFactorRequest.newBuilder().setSubject(subject)
        .setName(factor.getName()).build()).await(TIMEOUT);
  }
}

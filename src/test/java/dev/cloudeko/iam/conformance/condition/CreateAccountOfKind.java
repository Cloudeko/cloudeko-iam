package dev.cloudeko.iam.conformance.condition;

import static dev.cloudeko.iam.database.RunningDatabase.TIMEOUT;

import dev.cloudeko.iam.authentication.v1.Account;
import dev.cloudeko.iam.authentication.v1.CreateAccountRequest;
import dev.cloudeko.iam.conformance.Condition;
import dev.cloudeko.iam.conformance.Environment;
import java.util.Arrays;

/**
 * Creates an account with no identifier and no password, of a kind as it is written, as its own subject.
 */
public record CreateAccountOfKind(String id, String kind) implements Condition {

  @Override
  public void evaluate(Environment environment) throws Exception {
    Account.Kind named = Arrays.stream(Account.Kind.values()).filter(known -> known.name().equals(kind))
        .findFirst().orElse(Account.Kind.KIND_UNSPECIFIED);
    environment.iam().authentication
        .createAccount(CreateAccountRequest.newBuilder().setSubject("iam.cloudeko.dev/Account:accounts/" + id)
            .setAccountId(id).setKind(named).build())
        .await(TIMEOUT);
  }
}

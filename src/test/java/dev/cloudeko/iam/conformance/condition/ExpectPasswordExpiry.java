package dev.cloudeko.iam.conformance.condition;

import static dev.cloudeko.iam.database.RunningDatabase.TIMEOUT;
import static org.assertj.core.api.Assertions.assertThat;

import dev.cloudeko.iam.authentication.v1.Factor;
import dev.cloudeko.iam.authentication.v1.ListFactorsRequest;
import dev.cloudeko.iam.conformance.Condition;
import dev.cloudeko.iam.conformance.Environment;
import java.util.List;

/**
 * Lists the factors of an account as the account, and checks whether its password is given as expired.
 */
public record ExpectPasswordExpiry(String account, boolean expired) implements Condition {

  @Override
  public void evaluate(Environment environment) throws Exception {
    List<Factor> factors = environment.iam().authentication.listFactors(ListFactorsRequest.newBuilder()
        .setSubject("iam.cloudeko.dev/Account:" + account).setAccount(account).build()).await(TIMEOUT)
        .getFactorsList();
    assertThat(factors).filteredOn(factor -> factor.getKind() == Factor.Kind.PASSWORD).singleElement()
        .extracting(Factor::getExpired).isEqualTo(expired);
  }
}

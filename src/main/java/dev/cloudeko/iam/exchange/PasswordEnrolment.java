package dev.cloudeko.iam.exchange;

import dev.cloudeko.iam.authentication.v1.PasswordAnswer;
import dev.cloudeko.iam.identity.FactorService;
import dev.cloudeko.iam.schema.v1.Stage;
import io.vertx.core.Future;
import java.util.Optional;

/**
 * The enrolment of a new password. A password of fewer than 8 or more than 128 characters fails the answer with
 * {@code INVALID_ARGUMENT}.
 */
final class PasswordEnrolment implements Enrolling<PasswordAnswer> {

  private final FactorService factors;

  PasswordEnrolment(FactorService factors) {
    this.factors = factors;
  }

  @Override
  public PasswordAnswer prototype() {
    return PasswordAnswer.getDefaultInstance();
  }

  @Override
  public Evidence proves() {
    return Evidence.ENROLMENT;
  }

  @Override
  public Stage.Factor enrols() {
    return Stage.Factor.PASSWORD;
  }

  @Override
  public Future<Optional<Evidence>> verify(ExchangeRecord exchange, PasswordAnswer answer) {
    return exchange.claimant().account().compose(account -> account.isEmpty()
        ? Future.succeededFuture(Optional.empty())
        : factors.enrolPassword(account.get().getName(), answer.getPassword()).map(factor -> {
          exchange.enrol(factor);
          return Optional.of(Evidence.ENROLMENT);
        }));
  }
}

package dev.cloudeko.iam.exchange;

import dev.cloudeko.iam.authentication.v1.ProviderAnswer;
import dev.cloudeko.iam.identity.FactorService;
import dev.cloudeko.iam.schema.v1.Stage;
import io.vertx.core.Future;
import java.util.Optional;

/**
 * The link of an account at a provider to the account of the exchange: a sign-in at the provider enrols it as a
 * pending factor. A provider account that an account links already fails the answer with {@code ALREADY_EXISTS}.
 */
final class ProviderEnrolment extends ProviderChallenge implements Enrolling<ProviderAnswer> {

  ProviderEnrolment(ProviderSet providers, FactorService factors) {
    super(providers, factors);
  }

  @Override
  public Evidence proves() {
    return Evidence.ENROLMENT;
  }

  @Override
  public Stage.Factor enrols() {
    return Stage.Factor.PROVIDER;
  }

  @Override
  public Future<Optional<Evidence>> verify(ExchangeRecord exchange, ProviderAnswer answer) {
    return providers.trade(exchange, this, answer).compose(account -> account.isEmpty()
        ? Future.succeededFuture(Optional.empty())
        : exchange.claimant().requireAccount()
            .compose(owner -> factors.enrolProvider(owner.getName(), account.get())).map(factor -> {
              exchange.enrol(factor);
              return Optional.of(Evidence.ENROLMENT);
            }));
  }
}

package dev.cloudeko.iam.exchange;

import dev.cloudeko.iam.authentication.v1.TotpAnswer;
import dev.cloudeko.iam.identity.FactorService;
import dev.cloudeko.iam.identity.Proof;
import dev.cloudeko.iam.schema.authentication.v1.Tables;
import io.vertx.core.Future;
import java.util.Set;

/**
 * Signing in with a code of the TOTP authenticator of the account of the exchange, which proves possession.
 */
final class TotpVerifier extends FactorVerifier<TotpAnswer> {

  TotpVerifier(FactorService factors) {
    super(factors, Tables.Factor.Kind.TOTP, TotpAnswer.getDefaultInstance(),
        Evidence.of(Set.of(Proof.POSSESSION), false));
  }

  @Override
  Future<Set<Proof>> check(ExchangeRecord exchange, Tables.Factor factor, TotpAnswer answer) {
    return factors.verifyTotp(factor, answer.getCode());
  }
}

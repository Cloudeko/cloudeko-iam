package dev.cloudeko.iam.exchange;

import dev.cloudeko.iam.authentication.v1.RecoveryCodeAnswer;
import dev.cloudeko.iam.identity.FactorService;
import dev.cloudeko.iam.identity.Proof;
import dev.cloudeko.iam.schema.authentication.v1.Tables;
import io.vertx.core.Future;
import java.util.Set;

/**
 * Signing in with a recovery code of the account of the exchange, which proves possession; each code works once.
 */
final class RecoveryCodeVerifier extends FactorVerifier<RecoveryCodeAnswer> {

  RecoveryCodeVerifier(FactorService factors) {
    super(factors, Tables.Factor.Kind.RECOVERY_CODES, RecoveryCodeAnswer.getDefaultInstance(),
        Evidence.of(Set.of(Proof.POSSESSION), false));
  }

  @Override
  Future<Set<Proof>> check(ExchangeRecord exchange, Tables.Factor factor, RecoveryCodeAnswer answer) {
    return factors.verifyRecoveryCode(factor, answer.getCode());
  }
}

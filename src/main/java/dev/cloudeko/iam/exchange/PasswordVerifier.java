package dev.cloudeko.iam.exchange;

import dev.cloudeko.iam.IamException;
import dev.cloudeko.iam.authentication.v1.PasswordAnswer;
import dev.cloudeko.iam.identity.FactorService;
import dev.cloudeko.iam.identity.Proof;
import dev.cloudeko.iam.schema.authentication.v1.Tables;
import dev.cloudeko.iam.schema.v1.ExchangeDefinition;
import dev.cloudeko.iam.schema.v1.Stage;
import io.vertx.core.Future;
import io.vertx.grpc.common.GrpcStatus;
import java.util.Set;

/**
 * Signing in with the password of the account of the exchange, which proves knowledge. An account without a password
 * hashes a decoy, so that the answer takes as long as one to an account with a password. An expired password signs in
 * only when the exchange also enrols and activates a new one.
 */
final class PasswordVerifier extends FactorVerifier<PasswordAnswer> {

  PasswordVerifier(FactorService factors) {
    super(factors, Tables.Factor.Kind.PASSWORD, PasswordAnswer.getDefaultInstance(),
        Evidence.of(Set.of(Proof.KNOWLEDGE), false));
  }

  @Override
  Future<Set<Proof>> check(ExchangeRecord exchange, Tables.Factor factor, PasswordAnswer answer) {
    boolean isReplaced = exchange.definition().getStagesList().stream().anyMatch(
        stage -> stage.getEnrol() == Stage.Factor.PASSWORD)
        && exchange.definition().getCompletesList().contains(
            ExchangeDefinition.Completion.ACTIVATE_FACTOR);
    return factors.verifyPassword(factor, answer.getPassword()).compose(proofs -> proofs.isEmpty() || isReplaced
        ? Future.succeededFuture(proofs)
        : factors.isExpired(factor).compose(expired -> expired
            ? Future.failedFuture(new IamException(GrpcStatus.FAILED_PRECONDITION, "The password of "
                + factor.getParent() + " has expired, and the exchange " + exchange.definition().getName()
                + " activates no new one."))
            : Future.succeededFuture(proofs)));
  }

  @Override
  Future<Void> absent() {
    return factors.hashDecoy();
  }
}

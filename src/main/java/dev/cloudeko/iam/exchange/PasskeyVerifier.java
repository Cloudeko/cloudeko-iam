package dev.cloudeko.iam.exchange;

import com.google.protobuf.Any;
import dev.cloudeko.iam.authentication.v1.Challenge;
import dev.cloudeko.iam.authentication.v1.PasskeyAnswer;
import dev.cloudeko.iam.authentication.v1.PasskeyOptions;
import dev.cloudeko.iam.identity.FactorService;
import dev.cloudeko.iam.identity.Proof;
import dev.cloudeko.iam.schema.authentication.v1.Tables;
import io.vertx.core.Future;
import java.util.Set;

/**
 * Signing in with a passkey of the account of the exchange, which proves possession, inherence too when the
 * authenticator verified the user, and is phishing-resistant. The challenge holds the request options, whose challenge
 * is the nonce of the stage.
 */
final class PasskeyVerifier extends FactorVerifier<PasskeyAnswer> {

  PasskeyVerifier(FactorService factors) {
    super(factors, Tables.Factor.Kind.PASSKEY, PasskeyAnswer.getDefaultInstance(),
        Evidence.of(Set.of(Proof.POSSESSION, Proof.INHERENCE), true));
  }

  @Override
  public Future<Challenge> challenge(ExchangeRecord exchange) {
    return Future.succeededFuture(Challenge.newBuilder().setMethod(name())
        .setParameters(Any.pack(PasskeyOptions.newBuilder().setOptions(factors.webAuthn().request(exchange.nonce()
            .orElse(new byte[0])).encode()).build()))
        .build());
  }

  @Override
  Future<Set<Proof>> check(ExchangeRecord exchange, Tables.Factor factor, PasskeyAnswer answer) {
    return factors.verifyPasskey(factor, answer.getCredential(), exchange.nonce().orElse(new byte[0]));
  }
}

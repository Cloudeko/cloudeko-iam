package dev.cloudeko.iam.conformance.signing;

import static dev.cloudeko.iam.IamFixture.ANNE;

import dev.cloudeko.iam.conformance.KeyModule;
import dev.cloudeko.iam.conformance.Requirement;
import dev.cloudeko.iam.conformance.Summary;
import dev.cloudeko.iam.conformance.condition.CreateKey;
import dev.cloudeko.iam.conformance.condition.ExpectClaim;
import dev.cloudeko.iam.conformance.condition.ExpectPublicKeyVerification;
import dev.cloudeko.iam.conformance.condition.SignToken;
import dev.cloudeko.iam.conformance.condition.VerifyToken;
import dev.cloudeko.iam.crypto.v1.Algorithm;
import java.util.List;

@Summary("A signing key's JWT verifies with its published public key, and with Iam.")
final class PublicKeyPublication extends KeyModule {

  @Override
  protected void run() {
    prepareOrganization();
    for (Algorithm algorithm : List.of(Algorithm.RS256, Algorithm.ES256, Algorithm.EDDSA)) {
      String key = "keys/" + algorithm.name().toLowerCase();
      call(new CreateKey("acme.dev/Organization:organizations/acme", algorithm.name().toLowerCase(), algorithm));
      call(new SignToken(ANNE, key, 600, "at+jwt"));
      callAndContinueOnFailure(new VerifyToken(ANNE, key), Requirement.KEY_JWT);
      callAndContinueOnFailure(new ExpectClaim("sub", ANNE), Requirement.KEY_JWT);
      callAndContinueOnFailure(new ExpectPublicKeyVerification(key, algorithm), Requirement.KEY_JWT);
    }
  }
}

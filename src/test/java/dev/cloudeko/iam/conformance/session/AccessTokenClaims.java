package dev.cloudeko.iam.conformance.session;

import static dev.cloudeko.iam.IamFixture.ANNE;

import dev.cloudeko.iam.conformance.Requirement;
import dev.cloudeko.iam.conformance.Summary;
import dev.cloudeko.iam.conformance.condition.ExpectAccessTokenClaims;

@Summary("An access token is a JWT that a service verifies with the access token key, with its claims.")
final class AccessTokenClaims extends SessionModule {

  @Override
  protected void run() {
    signIn();
    callAndStopOnFailure(new ExpectAccessTokenClaims(ANNE), Requirement.ACCESS_TOKEN_CLAIMS);
  }
}

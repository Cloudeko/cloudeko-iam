package dev.cloudeko.iam.conformance.signing;

import static dev.cloudeko.iam.IamFixture.ANNE;

import dev.cloudeko.iam.conformance.KeyModule;
import dev.cloudeko.iam.conformance.Requirement;
import dev.cloudeko.iam.conformance.Summary;
import dev.cloudeko.iam.conformance.condition.ExpectRejection;
import dev.cloudeko.iam.conformance.condition.SetToken;
import dev.cloudeko.iam.conformance.condition.VerifyToken;
import dev.cloudeko.iam.crypto.v1.Rejected;
import java.util.List;

@Summary("Text that is not a token is rejected.")
final class JwtSyntax extends KeyModule {

  @Override
  protected void run() {
    prepareOauth();
    for (String token : List.of("", "not a token", "a.b.c", "....", "e30.e30.")) {
      call(new SetToken(token));
      call(new VerifyToken(ANNE, "keys/oauth"));
      callAndContinueOnFailure(new ExpectRejection(Rejected.Reason.MALFORMED), Requirement.JWT_FORGERY);
    }
  }
}

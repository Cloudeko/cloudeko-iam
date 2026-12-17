package dev.cloudeko.iam.conformance.password;

import static dev.cloudeko.iam.IamFixture.ANNE;

import dev.cloudeko.iam.conformance.AccountModule;
import dev.cloudeko.iam.conformance.Requirement;
import dev.cloudeko.iam.conformance.Summary;
import dev.cloudeko.iam.conformance.condition.AnswerPassword;
import dev.cloudeko.iam.conformance.condition.ExpectStatus;
import dev.cloudeko.iam.conformance.condition.SignIn;
import dev.cloudeko.iam.conformance.condition.StartExchange;
import io.vertx.grpc.common.GrpcStatus;

@Summary("A new password replaces the old one.")
final class PasswordReplacement extends AccountModule {

  @Override
  protected void run() {
    prepareAnne();
    call(new StartExchange(ANNE, "enrol-password", ""));
    call(new AnswerPassword("a brand new passphrase"));
    callAndContinueOnFailure(new SignIn(EMAIL, "a brand new passphrase"), Requirement.PASSWORD_REPLACE);
    callAndContinueOnFailure(new ExpectStatus(GrpcStatus.PERMISSION_DENIED, new SignIn(EMAIL, PASSWORD)),
        Requirement.PASSWORD_REPLACE);
  }
}

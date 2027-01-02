package dev.cloudeko.iam.conformance.password;

import static dev.cloudeko.iam.IamFixture.ANNE;

import dev.cloudeko.iam.conformance.AccountModule;
import dev.cloudeko.iam.conformance.Requirement;
import dev.cloudeko.iam.conformance.Summary;
import dev.cloudeko.iam.conformance.condition.AnswerPassword;
import dev.cloudeko.iam.conformance.condition.ExpectPasswordExpiry;
import dev.cloudeko.iam.conformance.condition.ExpectStatus;
import dev.cloudeko.iam.conformance.condition.ExpirePassword;
import dev.cloudeko.iam.conformance.condition.MovePasswordExpiry;
import dev.cloudeko.iam.conformance.condition.SignIn;
import dev.cloudeko.iam.conformance.condition.StartExchange;
import io.vertx.grpc.common.GrpcStatus;
import java.time.Duration;

@Summary("An expired password does not sign in alone, and a wrong one is still wrong.")
final class PasswordExpiry extends AccountModule {

  @Override
  protected void run() {
    prepareAnne();
    callAndContinueOnFailure(new ExpectPasswordExpiry("accounts/anne", false), Requirement.PASSWORD_EXPIRY);
    call(new StartExchange("", "sign-in", EMAIL));
    callAndStopOnFailure(new ExpirePassword(ANNE, "accounts/anne"), Requirement.PASSWORD_EXPIRY);
    call(new MovePasswordExpiry("accounts/anne", Duration.ofMinutes(-1)));
    callAndContinueOnFailure(new ExpectPasswordExpiry("accounts/anne", true), Requirement.PASSWORD_EXPIRY);
    callAndContinueOnFailure(new ExpectStatus(GrpcStatus.FAILED_PRECONDITION, new AnswerPassword(PASSWORD)),
        Requirement.PASSWORD_EXPIRY);
    callAndContinueOnFailure(new ExpectStatus(GrpcStatus.FAILED_PRECONDITION, new SignIn(EMAIL, PASSWORD)),
        Requirement.PASSWORD_EXPIRY);
    callAndContinueOnFailure(new ExpectStatus(GrpcStatus.PERMISSION_DENIED, new SignIn(EMAIL, "a wrong password")),
        Requirement.PASSWORD_EXPIRY);
  }
}

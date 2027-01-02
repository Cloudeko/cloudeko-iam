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

@Summary("An expired password is not its own replacement, and one that has not expired is.")
final class PasswordExpiryRepetition extends AccountModule {

  @Override
  protected void run() {
    prepareAnne();
    call(new StartExchange(ANNE, "enrol-password", ""));
    callAndContinueOnFailure(new AnswerPassword(PASSWORD), Requirement.PASSWORD_EXPIRY);
    call(new ExpirePassword(ANNE, "accounts/anne"));
    call(new MovePasswordExpiry("accounts/anne", Duration.ofMinutes(-1)));
    call(new StartExchange(ANNE, "enrol-password", ""));
    callAndContinueOnFailure(new ExpectStatus(GrpcStatus.INVALID_ARGUMENT, new AnswerPassword(PASSWORD)),
        Requirement.PASSWORD_EXPIRY);
    call(new StartExchange("", "sign-in-and-new-password", EMAIL));
    call(new AnswerPassword(PASSWORD));
    callAndContinueOnFailure(new ExpectStatus(GrpcStatus.INVALID_ARGUMENT, new AnswerPassword(PASSWORD)),
        Requirement.PASSWORD_EXPIRY);
    callAndContinueOnFailure(new ExpectPasswordExpiry("accounts/anne", true), Requirement.PASSWORD_EXPIRY);
    callAndStopOnFailure(new AnswerPassword("a brand new passphrase"), Requirement.PASSWORD_EXPIRY);
    callAndContinueOnFailure(new SignIn(EMAIL, "a brand new passphrase"), Requirement.PASSWORD_EXPIRY);
  }
}

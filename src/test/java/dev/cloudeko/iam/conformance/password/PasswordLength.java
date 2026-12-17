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
import java.util.List;

@Summary("A password has 8 to 128 characters.")
final class PasswordLength extends AccountModule {

  @Override
  protected void run() {
    prepareAnne();
    for (int length : List.of(0, 1, 7, 129, 1000)) {
      call(new StartExchange(ANNE, "enrol-password", ""));
      callAndContinueOnFailure(new ExpectStatus(GrpcStatus.INVALID_ARGUMENT, new AnswerPassword("x".repeat(length))),
          Requirement.PASSWORD_LENGTH);
    }
    for (int length : List.of(8, 128)) {
      call(new StartExchange(ANNE, "enrol-password", ""));
      callAndContinueOnFailure(new AnswerPassword("p".repeat(length)), Requirement.PASSWORD_LENGTH);
      callAndContinueOnFailure(new SignIn(EMAIL, "p".repeat(length)), Requirement.PASSWORD_LENGTH);
    }
  }
}

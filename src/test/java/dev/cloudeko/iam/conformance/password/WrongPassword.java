package dev.cloudeko.iam.conformance.password;

import dev.cloudeko.iam.conformance.AccountModule;
import dev.cloudeko.iam.conformance.Requirement;
import dev.cloudeko.iam.conformance.Summary;
import dev.cloudeko.iam.conformance.condition.AnswerPassword;
import dev.cloudeko.iam.conformance.condition.ExpectStatus;
import dev.cloudeko.iam.conformance.condition.StartExchange;
import io.vertx.grpc.common.GrpcStatus;
import java.util.List;
import java.util.Set;

@Summary("Any other password is wrong.")
final class WrongPassword extends AccountModule {

  @Override
  protected void run() {
    prepareAnne();
    for (String guess : List.of("Correct horse battery staple", "correct horse battery staple ", "correct horse",
        "correct horse battery stapl", "", "CORRECT HORSE BATTERY STAPLE")) {
      call(new StartExchange("", "sign-in", EMAIL));
      callAndContinueOnFailure(new ExpectStatus(Set.of(GrpcStatus.PERMISSION_DENIED, GrpcStatus.INVALID_ARGUMENT),
          new AnswerPassword(guess)), Requirement.PASSWORD_SIGN_IN);
    }
  }
}

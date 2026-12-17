package dev.cloudeko.iam.conformance.password;

import dev.cloudeko.iam.conformance.AccountModule;
import dev.cloudeko.iam.conformance.Requirement;
import dev.cloudeko.iam.conformance.Summary;
import dev.cloudeko.iam.conformance.condition.AnswerPassword;
import dev.cloudeko.iam.conformance.condition.ExpectStatus;
import dev.cloudeko.iam.conformance.condition.RenameTable;
import dev.cloudeko.iam.conformance.condition.StartExchange;
import io.vertx.grpc.common.GrpcStatus;

@Summary("An account that cannot be read fails the sign-in as an internal error, never as a wrong password.")
final class PasswordStorageFailure extends AccountModule {

  @Override
  protected void run() {
    prepareAnne();
    call(new StartExchange("", "sign-in", EMAIL));
    call(new RenameTable("iam_account", "iam_account_away"));
    try {
      callAndStopOnFailure(new ExpectStatus(GrpcStatus.INTERNAL, new AnswerPassword(PASSWORD)), Requirement.EXCHANGE_STORAGE);
    } finally {
      call(new RenameTable("iam_account_away", "iam_account"));
    }
  }
}

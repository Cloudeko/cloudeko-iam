package dev.cloudeko.iam.conformance.session;

import dev.cloudeko.iam.conformance.Requirement;
import dev.cloudeko.iam.conformance.Summary;
import dev.cloudeko.iam.conformance.condition.Authenticate;
import dev.cloudeko.iam.conformance.condition.ExpectStatus;
import dev.cloudeko.iam.conformance.condition.RenameTable;
import io.vertx.grpc.common.GrpcStatus;

@Summary("A session whose account cannot be read fails as an internal error, never as signed out.")
final class AccountStorageFailure extends SessionModule {

  @Override
  protected void run() {
    signIn();
    call(new RenameTable("iam_account", "iam_account_away"));
    try {
      callAndStopOnFailure(new ExpectStatus(GrpcStatus.INTERNAL, new Authenticate()), Requirement.SESSION_STORAGE);
    } finally {
      call(new RenameTable("iam_account_away", "iam_account"));
    }
  }
}

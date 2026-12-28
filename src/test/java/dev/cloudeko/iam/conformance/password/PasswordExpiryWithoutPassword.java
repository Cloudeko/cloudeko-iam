package dev.cloudeko.iam.conformance.password;

import dev.cloudeko.iam.conformance.AccountModule;
import dev.cloudeko.iam.conformance.Requirement;
import dev.cloudeko.iam.conformance.Summary;
import dev.cloudeko.iam.conformance.condition.CreateAccountOfKind;
import dev.cloudeko.iam.conformance.condition.ExpectStatus;
import dev.cloudeko.iam.conformance.condition.ExpirePassword;
import dev.cloudeko.iam.conformance.condition.StartExchange;
import io.vertx.grpc.common.GrpcStatus;

@Summary("An account without a password has none that expires.")
final class PasswordExpiryWithoutPassword extends AccountModule {

  private static final String MALLORY = "iam.cloudeko.dev/Account:accounts/mallory";

  @Override
  protected void run() {
    prepareAnne();
    call(new CreateAccountOfKind("mallory", "HUMAN"));
    callAndContinueOnFailure(new ExpectStatus(GrpcStatus.FAILED_PRECONDITION, new ExpirePassword(MALLORY,
        "accounts/mallory")), Requirement.PASSWORD_EXPIRY);
    call(new StartExchange(MALLORY, "enrol-password", ""));
    callAndContinueOnFailure(new ExpectStatus(GrpcStatus.FAILED_PRECONDITION, new ExpirePassword(MALLORY,
        "accounts/mallory")), Requirement.PASSWORD_EXPIRY);
  }
}

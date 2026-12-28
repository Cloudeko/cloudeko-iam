package dev.cloudeko.iam.conformance.password;

import dev.cloudeko.iam.conformance.AccountModule;
import dev.cloudeko.iam.conformance.Requirement;
import dev.cloudeko.iam.conformance.Summary;
import dev.cloudeko.iam.conformance.condition.ExpectPasswordHash;
import dev.cloudeko.iam.conformance.condition.ExpectStatus;
import dev.cloudeko.iam.conformance.condition.SignIn;
import dev.cloudeko.iam.conformance.condition.StorePasswordHash;
import io.vertx.grpc.common.GrpcStatus;

@Summary("The right password replaces a hash of another cost with one of the current options.")
final class PasswordHashUpgrade extends AccountModule {

  static final String OUTDATED_HASH = "$argon2id$v=19$m=2048,t=2,p=2$Y2xvdWRla28taWFtLW9sZA$A7V9CSpsyz+J100/nma7JEUc+hOflPj3o2BFYLddiF8";
  static final String CURRENT_PARAMETERS = "$argon2id$v=19$m=1024,t=1,p=1$";

  @Override
  protected void run() {
    prepareAnne();
    callAndStopOnFailure(new ExpectPasswordHash("accounts/anne", CURRENT_PARAMETERS), Requirement.PASSWORD_HASH);
    call(new StorePasswordHash("accounts/anne", OUTDATED_HASH));
    callAndContinueOnFailure(new ExpectStatus(GrpcStatus.PERMISSION_DENIED, new SignIn(EMAIL, "a wrong password")),
        Requirement.PASSWORD_HASH);
    callAndContinueOnFailure(new ExpectPasswordHash("accounts/anne", OUTDATED_HASH), Requirement.PASSWORD_HASH);
    callAndStopOnFailure(new SignIn(EMAIL, PASSWORD), Requirement.PASSWORD_HASH);
    callAndContinueOnFailure(new ExpectPasswordHash("accounts/anne", CURRENT_PARAMETERS), Requirement.PASSWORD_HASH);
    callAndContinueOnFailure(new SignIn(EMAIL, PASSWORD), Requirement.PASSWORD_HASH);
    callAndContinueOnFailure(new ExpectStatus(GrpcStatus.PERMISSION_DENIED, new SignIn(EMAIL, "a wrong password")),
        Requirement.PASSWORD_HASH);
  }
}

package dev.cloudeko.iam.conformance.identifier;

import dev.cloudeko.iam.conformance.AccountModule;
import dev.cloudeko.iam.conformance.Requirement;
import dev.cloudeko.iam.conformance.Summary;
import dev.cloudeko.iam.conformance.condition.AddIdentifier;
import dev.cloudeko.iam.conformance.condition.CreateAccountOfKind;
import dev.cloudeko.iam.conformance.condition.ExpectStatus;
import io.vertx.grpc.common.GrpcStatus;

@Summary("An identifier is added only to an account that the subject administers.")
final class IdentifierOwner extends AccountModule {

  @Override
  protected void run() {
    prepareAnne();
    call(new CreateAccountOfKind("mallory", "HUMAN"));
    callAndStopOnFailure(
        new ExpectStatus(GrpcStatus.PERMISSION_DENIED, new AddIdentifier("iam.cloudeko.dev/Account:accounts/mallory",
            "accounts/anne", "email", "mallory@evil.dev")),
        Requirement.IDENTIFIER_OWNER);
  }
}

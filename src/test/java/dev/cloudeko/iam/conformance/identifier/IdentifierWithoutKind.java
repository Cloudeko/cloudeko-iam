package dev.cloudeko.iam.conformance.identifier;

import static dev.cloudeko.iam.IamFixture.ANNE;

import dev.cloudeko.iam.conformance.AccountModule;
import dev.cloudeko.iam.conformance.Requirement;
import dev.cloudeko.iam.conformance.Summary;
import dev.cloudeko.iam.conformance.condition.AddIdentifier;
import dev.cloudeko.iam.conformance.condition.ExpectIdentifier;
import dev.cloudeko.iam.conformance.condition.ExpectStatus;
import io.vertx.grpc.common.GrpcStatus;

@Summary("An identifier that names no kind takes the first kind whose match it meets.")
final class IdentifierWithoutKind extends AccountModule {

  @Override
  protected void run() {
    prepareAnne();
    callAndContinueOnFailure(new AddIdentifier(ANNE, "accounts/anne", "", " Anne.Smith@Example.COM "),
        Requirement.IDENTIFIER_FORMAT);
    callAndContinueOnFailure(new ExpectIdentifier("email", "anne.smith@example.com", "accounts/anne"),
        Requirement.IDENTIFIER_FORMAT);
    callAndContinueOnFailure(new AddIdentifier(ANNE, "accounts/anne", "", "Anne_Smith"), Requirement.IDENTIFIER_FORMAT);
    callAndContinueOnFailure(new ExpectIdentifier("username", "anne_smith", "accounts/anne"), Requirement.IDENTIFIER_FORMAT);
    callAndContinueOnFailure(new ExpectStatus(GrpcStatus.INVALID_ARGUMENT, new AddIdentifier(ANNE, "accounts/anne",
        "", "!!")), Requirement.IDENTIFIER_FORMAT);
  }
}

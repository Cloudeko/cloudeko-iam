package dev.cloudeko.iam.conformance.identifier;

import static dev.cloudeko.iam.IamFixture.ANNE;

import dev.cloudeko.iam.conformance.AccountModule;
import dev.cloudeko.iam.conformance.Requirement;
import dev.cloudeko.iam.conformance.Summary;
import dev.cloudeko.iam.conformance.condition.CreateAccountOfKind;
import dev.cloudeko.iam.conformance.condition.ExpectIdentifierValues;
import dev.cloudeko.iam.conformance.condition.ExpectStatus;
import dev.cloudeko.iam.conformance.condition.ListIdentifiers;
import io.vertx.grpc.common.GrpcStatus;
import java.util.List;

@Summary("An account lists its own identifiers to itself only.")
final class IdentifierList extends AccountModule {

  @Override
  protected void run() {
    prepareAnne();
    call(new CreateAccountOfKind("mallory", "HUMAN"));
    callAndStopOnFailure(new ListIdentifiers(ANNE, "accounts/anne"), Requirement.IDENTIFIER_LIST);
    callAndContinueOnFailure(new ExpectIdentifierValues(List.of(EMAIL)), Requirement.IDENTIFIER_LIST);
    callAndContinueOnFailure(
        new ExpectStatus(GrpcStatus.PERMISSION_DENIED, new ListIdentifiers("iam.cloudeko.dev/Account:accounts/mallory",
            "accounts/anne")),
        Requirement.IDENTIFIER_LIST);
  }
}

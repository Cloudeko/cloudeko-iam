package dev.cloudeko.iam.conformance.identifier;

import static dev.cloudeko.iam.IamFixture.ANNE;

import dev.cloudeko.iam.conformance.AccountModule;
import dev.cloudeko.iam.conformance.Requirement;
import dev.cloudeko.iam.conformance.Summary;
import dev.cloudeko.iam.conformance.condition.AddIdentifier;
import dev.cloudeko.iam.conformance.condition.ExpectStatus;
import io.vertx.grpc.common.GrpcStatus;
import java.util.List;

@Summary("An identifier's kind is one that the declaration names.")
final class IdentifierKind extends AccountModule {

  @Override
  protected void run() {
    prepareAnne();
    for (String kind : List.of("EMAIL", "passport")) {
      callAndContinueOnFailure(new ExpectStatus(GrpcStatus.INVALID_ARGUMENT, new AddIdentifier(ANNE, "accounts/anne",
          kind, EMAIL)), Requirement.IDENTIFIER_FORMAT);
    }
  }
}

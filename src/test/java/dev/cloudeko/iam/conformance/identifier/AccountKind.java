package dev.cloudeko.iam.conformance.identifier;

import dev.cloudeko.iam.conformance.AccountModule;
import dev.cloudeko.iam.conformance.Requirement;
import dev.cloudeko.iam.conformance.Summary;
import dev.cloudeko.iam.conformance.condition.CreateAccountOfKind;
import dev.cloudeko.iam.conformance.condition.ExpectStatus;
import io.vertx.grpc.common.GrpcStatus;
import java.util.List;

@Summary("An account's kind is HUMAN or SERVICE.")
final class AccountKind extends AccountModule {

  @Override
  protected void run() {
    prepareAnne();
    for (String kind : List.of("", "PERSON", "human", "ROBOT")) {
      callAndContinueOnFailure(new ExpectStatus(GrpcStatus.INVALID_ARGUMENT, new CreateAccountOfKind("bob", kind)),
          Requirement.ACCOUNT_KIND);
    }
  }
}

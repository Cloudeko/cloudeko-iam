package dev.cloudeko.iam.conformance.check;

import static dev.cloudeko.iam.IamFixture.ANNE;

import dev.cloudeko.iam.conformance.AccessModule;
import dev.cloudeko.iam.conformance.Requirement;
import dev.cloudeko.iam.conformance.Summary;
import dev.cloudeko.iam.conformance.condition.Check;
import dev.cloudeko.iam.conformance.condition.ExpectStatus;
import io.vertx.grpc.common.GrpcStatus;
import java.util.List;

@Summary("A principal is of the form type:id, with names that OpenFGA takes.")
final class PrincipalForm extends AccessModule {

  @Override
  protected void run() {
    prepareLedger();
    for (String principal : List.of("bob", "accounts/bob", "iam.cloudeko.dev/Account:", "iam.cloudeko.dev/Account:*",
        "iam.cloudeko.dev/Account:accounts/bob#member", "iam.cloudeko.dev/Account:accounts/bob:v2",
        "iam.cloudeko.dev/Account:accounts/b ob",
        "iam.cloudeko.dev/Account:accounts/bob\n", "iam@dev/Account:accounts/bob", "t".repeat(255) + ":accounts/bob",
        "iam.cloudeko.dev/Account:" + "b".repeat(512))) {
      callAndContinueOnFailure(new ExpectStatus(GrpcStatus.INVALID_ARGUMENT, new Check(ANNE, principal,
          "acme.dev/Project:projects/ledger", "can_view")), Requirement.ACCESS_PRINCIPAL);
    }
    callAndContinueOnFailure(new ExpectStatus(GrpcStatus.INVALID_ARGUMENT, new Check("iam.cloudeko.dev/Account:accounts/a"
        + "n".repeat(512), "acme.dev/Project:projects/ledger", "can_view")), Requirement.ACCESS_PRINCIPAL);
  }
}

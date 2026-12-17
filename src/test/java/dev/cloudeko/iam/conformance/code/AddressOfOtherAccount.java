package dev.cloudeko.iam.conformance.code;

import static dev.cloudeko.iam.IamFixture.ANNE;

import dev.cloudeko.iam.conformance.AccountModule;
import dev.cloudeko.iam.conformance.Requirement;
import dev.cloudeko.iam.conformance.Summary;
import dev.cloudeko.iam.conformance.condition.CreateAccount;
import dev.cloudeko.iam.conformance.condition.ExpectStatus;
import dev.cloudeko.iam.conformance.condition.StartExchange;
import io.vertx.grpc.common.GrpcStatus;

@Summary("An account verifies only an address of its own.")
final class AddressOfOtherAccount extends AccountModule {

  @Override
  protected void run() {
    prepareAnne();
    call(new CreateAccount("bob", "bob@acme.dev", "another long passphrase"));
    callAndContinueOnFailure(new ExpectStatus(GrpcStatus.NOT_FOUND, new StartExchange(ANNE, "verify", "bob@acme.dev")),
        Requirement.CODE_OWNER);
    callAndContinueOnFailure(new ExpectStatus(GrpcStatus.NOT_FOUND, new StartExchange(ANNE, "verify",
        "nobody@acme.dev")), Requirement.CODE_OWNER);
  }
}

package dev.cloudeko.iam.conformance.identifier;

import static dev.cloudeko.iam.IamFixture.ANNE;

import dev.cloudeko.iam.conformance.AccountModule;
import dev.cloudeko.iam.conformance.Requirement;
import dev.cloudeko.iam.conformance.Summary;
import dev.cloudeko.iam.conformance.condition.AddIdentifier;
import dev.cloudeko.iam.conformance.condition.AnswerCode;
import dev.cloudeko.iam.conformance.condition.Authenticate;
import dev.cloudeko.iam.conformance.condition.CreateAccountOfKind;
import dev.cloudeko.iam.conformance.condition.ExpectPrincipalAccount;
import dev.cloudeko.iam.conformance.condition.ExpectStatus;
import dev.cloudeko.iam.conformance.condition.SignIn;
import dev.cloudeko.iam.conformance.condition.StartExchange;
import io.vertx.grpc.common.GrpcStatus;

@Summary("Another account adds a verified address, cannot verify it, and takes none of its sign-ins.")
final class IdentifierUniqueness extends AccountModule {

  @Override
  protected void run() {
    prepareAnne();
    call(new StartExchange(ANNE, "verify", EMAIL));
    call(new AnswerCode());
    call(new CreateAccountOfKind("mallory", "HUMAN"));
    callAndContinueOnFailure(
        new AddIdentifier("iam.cloudeko.dev/Account:accounts/mallory", "accounts/mallory", "email", "ANNE@acme.dev"),
        Requirement.IDENTIFIER_UNIQUE);
    call(new StartExchange("iam.cloudeko.dev/Account:accounts/mallory", "verify", EMAIL));
    callAndContinueOnFailure(new ExpectStatus(GrpcStatus.ALREADY_EXISTS, new AnswerCode()),
        Requirement.IDENTIFIER_UNIQUE);
    callAndStopOnFailure(new SignIn(EMAIL, PASSWORD), Requirement.IDENTIFIER_UNIQUE);
    callAndStopOnFailure(new Authenticate(), Requirement.IDENTIFIER_UNIQUE);
    callAndStopOnFailure(new ExpectPrincipalAccount("accounts/anne"), Requirement.IDENTIFIER_UNIQUE);
  }
}

package dev.cloudeko.iam.conformance.passkey;

import static dev.cloudeko.iam.IamFixture.ANNE;

import dev.cloudeko.iam.conformance.Requirement;
import dev.cloudeko.iam.conformance.Summary;
import dev.cloudeko.iam.conformance.condition.AnswerPasskeyCreation;
import dev.cloudeko.iam.conformance.condition.CreatePasskeyClient;
import dev.cloudeko.iam.conformance.condition.ExpectStatus;
import dev.cloudeko.iam.conformance.condition.StartExchange;
import io.vertx.grpc.common.GrpcStatus;

@Summary("An answer from an origin that the relying party does not name is wrong.")
final class PasskeyOrigin extends PasskeyModule {

  @Override
  protected void run() {
    prepareAnne();
    call(new CreatePasskeyClient("https://acme.example"));
    call(new StartExchange(ANNE, "enrol-passkey", ""));
    callAndStopOnFailure(new ExpectStatus(GrpcStatus.PERMISSION_DENIED, new AnswerPasskeyCreation()),
        Requirement.PASSKEY_ORIGIN);
  }
}

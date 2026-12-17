package dev.cloudeko.iam.conformance.identifier;

import static dev.cloudeko.iam.IamFixture.ANNE;

import dev.cloudeko.iam.authentication.v1.Factor;
import dev.cloudeko.iam.conformance.AccountModule;
import dev.cloudeko.iam.conformance.Requirement;
import dev.cloudeko.iam.conformance.Summary;
import dev.cloudeko.iam.conformance.Value;
import dev.cloudeko.iam.conformance.condition.AnswerTotp;
import dev.cloudeko.iam.conformance.condition.CreateAccountOfKind;
import dev.cloudeko.iam.conformance.condition.ExpectFactorKinds;
import dev.cloudeko.iam.conformance.condition.ExpectStatus;
import dev.cloudeko.iam.conformance.condition.KeepTotpSecret;
import dev.cloudeko.iam.conformance.condition.ListFactors;
import dev.cloudeko.iam.conformance.condition.StartExchange;
import io.vertx.grpc.common.GrpcStatus;
import java.util.List;

@Summary("An account lists its own active factors to itself only, without a pending enrolment.")
final class FactorList extends AccountModule {

  @Override
  protected void run() {
    prepareAnne();
    call(new CreateAccountOfKind("mallory", "HUMAN"));
    call(new StartExchange(ANNE, "enrol-totp", ""));
    call(new KeepTotpSecret(Value.TOTP_SECRET));
    callAndContinueOnFailure(new ExpectFactorKinds(ANNE, "accounts/anne", List.of(Factor.Kind.PASSWORD)),
        Requirement.FACTOR_LIST);
    call(new AnswerTotp(Value.TOTP_SECRET, -1));
    callAndContinueOnFailure(new ExpectFactorKinds(ANNE, "accounts/anne", List.of(Factor.Kind.PASSWORD,
        Factor.Kind.TOTP)), Requirement.FACTOR_LIST);
    callAndContinueOnFailure(
        new ExpectStatus(GrpcStatus.PERMISSION_DENIED, new ListFactors("iam.cloudeko.dev/Account:accounts/mallory",
            "accounts/anne")),
        Requirement.FACTOR_LIST);
  }
}

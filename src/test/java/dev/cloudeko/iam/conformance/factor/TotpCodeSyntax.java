package dev.cloudeko.iam.conformance.factor;

import dev.cloudeko.iam.conformance.AccountModule;
import dev.cloudeko.iam.conformance.Requirement;
import dev.cloudeko.iam.conformance.Summary;
import dev.cloudeko.iam.conformance.condition.AnswerTotpText;
import dev.cloudeko.iam.conformance.condition.ExpectStatus;
import io.vertx.grpc.common.GrpcStatus;
import java.util.List;

@Summary("A code that is not six digits is wrong.")
final class TotpCodeSyntax extends AccountModule {

  @Override
  protected void run() {
    prepareAnne();
    enrolTotp();
    for (String code : List.of("", "12345", "1234567", "abcdef", " 123456")) {
      passPasswordStage();
      callAndContinueOnFailure(new ExpectStatus(GrpcStatus.PERMISSION_DENIED, new AnswerTotpText(code)),
          Requirement.TOTP_WRONG);
    }
  }
}

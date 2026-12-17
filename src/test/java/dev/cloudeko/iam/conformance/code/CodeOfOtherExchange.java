package dev.cloudeko.iam.conformance.code;

import static dev.cloudeko.iam.IamFixture.ANNE;

import dev.cloudeko.iam.conformance.AccountModule;
import dev.cloudeko.iam.conformance.Requirement;
import dev.cloudeko.iam.conformance.Summary;
import dev.cloudeko.iam.conformance.Value;
import dev.cloudeko.iam.conformance.condition.ExpectForeignCodeRefusal;
import dev.cloudeko.iam.conformance.condition.KeepExchange;
import dev.cloudeko.iam.conformance.condition.StartExchange;

@Summary("A code of another exchange is wrong.")
final class CodeOfOtherExchange extends AccountModule {

  @Override
  protected void run() {
    prepareAnne();
    call(new StartExchange(ANNE, "verify", EMAIL));
    call(new KeepExchange(Value.OTHER_EXCHANGE));
    call(new StartExchange(ANNE, "verify", EMAIL));
    callAndStopOnFailure(new ExpectForeignCodeRefusal(Value.OTHER_EXCHANGE), Requirement.CODE_PROOF);
  }
}

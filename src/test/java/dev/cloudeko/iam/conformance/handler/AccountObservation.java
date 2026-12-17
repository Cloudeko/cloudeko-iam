package dev.cloudeko.iam.conformance.handler;

import dev.cloudeko.iam.conformance.AccountModule;
import dev.cloudeko.iam.conformance.Requirement;
import dev.cloudeko.iam.conformance.Summary;
import dev.cloudeko.iam.conformance.Value;
import dev.cloudeko.iam.conformance.condition.CreateAccount;
import dev.cloudeko.iam.conformance.condition.DeleteAccount;
import dev.cloudeko.iam.conformance.condition.ExpectNames;
import dev.cloudeko.iam.conformance.condition.ObserveAccounts;
import java.util.List;

@Summary("The handlers of accounts hear of each account that is created and deleted.")
final class AccountObservation extends AccountModule {

  @Override
  protected void run() {
    prepareAnne();
    call(new ObserveAccounts());
    call(new CreateAccount("bob", "bob@acme.dev", "another long passphrase"));
    call(new DeleteAccount("iam.cloudeko.dev/Account:accounts/bob", "accounts/bob"));
    callAndContinueOnFailure(new ExpectNames(Value.ACCOUNT_CREATES, List.of("accounts/bob")), Requirement.HANDLER_ACCOUNT);
    callAndContinueOnFailure(new ExpectNames(Value.ACCOUNT_DELETES, List.of("accounts/bob")), Requirement.HANDLER_ACCOUNT);
  }
}

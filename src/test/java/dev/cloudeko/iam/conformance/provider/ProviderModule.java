package dev.cloudeko.iam.conformance.provider;

import static dev.cloudeko.iam.IamFixture.ANNE;

import dev.cloudeko.iam.conformance.AccountModule;
import dev.cloudeko.iam.conformance.condition.AnswerCode;
import dev.cloudeko.iam.conformance.condition.StartExchange;

/**
 * A scenario of providers, which can start with anne's email address verified.
 */
abstract class ProviderModule extends AccountModule {

  /**
   * Prepares anne's account, and verifies her email address.
   */
  final void prepareVerifiedAnne() {
    prepareAnne();
    call(new StartExchange(ANNE, "verify", EMAIL));
    call(new AnswerCode());
  }
}

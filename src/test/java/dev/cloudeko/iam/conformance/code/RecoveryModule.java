package dev.cloudeko.iam.conformance.code;

import static dev.cloudeko.iam.IamFixture.ANNE;

import dev.cloudeko.iam.conformance.AccountModule;
import dev.cloudeko.iam.conformance.condition.VerifyAddress;

/**
 * A scenario of recoveries, which starts with anne's email address verified.
 */
abstract class RecoveryModule extends AccountModule {

  /**
   * Prepares anne's account, and verifies her email address.
   */
  final void prepareVerifiedAnne() {
    prepareAnne();
    call(new VerifyAddress(ANNE, EMAIL));
  }
}

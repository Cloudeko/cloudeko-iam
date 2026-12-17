package dev.cloudeko.iam.conformance.session;

import dev.cloudeko.iam.conformance.AccountModule;
import dev.cloudeko.iam.conformance.condition.SignIn;

/**
 * A scenario of sessions, which starts with anne signed in with her password.
 */
abstract class SessionModule extends AccountModule {

  /**
   * Prepares anne's account and signs her in.
   */
  final void signIn() {
    prepareAnne();
    call(new SignIn(EMAIL, PASSWORD));
  }
}

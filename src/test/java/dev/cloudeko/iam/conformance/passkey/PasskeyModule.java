package dev.cloudeko.iam.conformance.passkey;

import static dev.cloudeko.iam.IamFixture.ANNE;

import dev.cloudeko.iam.conformance.AccountModule;
import dev.cloudeko.iam.conformance.condition.AnswerPasskeyCreation;
import dev.cloudeko.iam.conformance.condition.CreatePasskeyClient;
import dev.cloudeko.iam.conformance.condition.StartExchange;

/**
 * A scenario of passkeys, with a browser at the origin of Acme that keeps the passkeys that it makes.
 */
abstract class PasskeyModule extends AccountModule {

  static final String ORIGIN = "https://acme.dev";

  /**
   * Makes the browser, and enrols a passkey for anne with it.
   */
  final void enrolPasskey() {
    call(new CreatePasskeyClient(ORIGIN));
    call(new StartExchange(ANNE, "enrol-passkey", ""));
    call(new AnswerPasskeyCreation());
  }
}

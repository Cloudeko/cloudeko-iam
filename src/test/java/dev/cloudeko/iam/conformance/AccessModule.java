package dev.cloudeko.iam.conformance;

import static dev.cloudeko.iam.IamFixture.ANNE;

import dev.cloudeko.iam.conformance.condition.CreateObject;

/**
 * A scenario of access, which starts with anne's organization acme and its project ledger.
 */
public abstract class AccessModule extends ConformanceModule {

  /**
   * Makes acme and ledger known, as anne.
   */
  protected final void prepareLedger() {
    call(new CreateObject(ANNE, "acme.dev/Organization:organizations/acme", ""));
    call(new CreateObject(ANNE, "acme.dev/Project:projects/ledger", "acme.dev/Organization:organizations/acme"));
  }

  /**
   * Makes acme, ledger and the groups finance and audit known, as anne.
   */
  protected final void prepareGroups() {
    prepareLedger();
    call(new CreateObject(ANNE, "acme.dev/Group:groups/finance", "acme.dev/Organization:organizations/acme"));
    call(new CreateObject(ANNE, "acme.dev/Group:groups/audit", "acme.dev/Organization:organizations/acme"));
  }
}

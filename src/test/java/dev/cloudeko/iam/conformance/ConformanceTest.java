package dev.cloudeko.iam.conformance;

import dev.cloudeko.iam.IamFixture;
import dev.cloudeko.iam.conformance.agreement.AgreementPlan;
import dev.cloudeko.iam.conformance.check.CheckPlan;
import dev.cloudeko.iam.conformance.code.CodePlan;
import dev.cloudeko.iam.conformance.declaration.DeclarationPlan;
import dev.cloudeko.iam.conformance.encryption.EncryptionPlan;
import dev.cloudeko.iam.conformance.exchange.ExchangePlan;
import dev.cloudeko.iam.conformance.factor.FactorPlan;
import dev.cloudeko.iam.conformance.grant.GrantPlan;
import dev.cloudeko.iam.conformance.handler.HandlerPlan;
import dev.cloudeko.iam.conformance.identifier.IdentifierPlan;
import dev.cloudeko.iam.conformance.list.ListPlan;
import dev.cloudeko.iam.conformance.object.ObjectPlan;
import dev.cloudeko.iam.conformance.passkey.PasskeyPlan;
import dev.cloudeko.iam.conformance.password.PasswordPlan;
import dev.cloudeko.iam.conformance.provider.ProviderPlan;
import dev.cloudeko.iam.conformance.rotation.RotationPlan;
import dev.cloudeko.iam.conformance.session.SessionPlan;
import dev.cloudeko.iam.conformance.signing.SigningPlan;
import dev.cloudeko.iam.database.RunningDatabase;
import dev.cloudeko.iam.database.TestDatabase;
import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.DynamicContainer;
import org.junit.jupiter.api.DynamicNode;
import org.junit.jupiter.api.DynamicTest;
import org.junit.jupiter.api.TestFactory;
import org.junit.jupiter.api.TestInstance;

/**
 * Runs every module of every plan in every variant, each on a Cloudeko IAM of its own. The variants are grouped by their
 * database, which runs only while its group does, so that one database at a time takes memory.
 */
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
class ConformanceTest {

  static final List<Plan> PLANS = List.of(new SessionPlan(), new ExchangePlan(), new CodePlan(),
      new PasswordPlan(), new IdentifierPlan(), new FactorPlan(), new PasskeyPlan(), new HandlerPlan(), new ObjectPlan(),
      new GrantPlan(), new CheckPlan(), new ListPlan(), new AgreementPlan(), new DeclarationPlan(),
      new EncryptionPlan(), new RotationPlan(), new SigningPlan(), new ProviderPlan());

  private TestDatabase current;
  private RunningDatabase running;

  @AfterAll
  void closeDatabase() throws Exception {
    close();
  }

  @TestFactory
  Stream<DynamicNode> databases() {
    return TestDatabase.selected().stream().map(database -> DynamicContainer.dynamicContainer(database.name(),
        PLANS.stream().map(plan -> DynamicContainer.dynamicContainer(plan.name(), Variant.on(database).stream()
            .map(variant -> DynamicContainer.dynamicContainer(variant.toString(), plan.modules().stream()
                .map(module -> module.get()).filter(module -> module.appliesTo(variant) && selected(module))
                .map(module -> DynamicTest.dynamicTest(module.summary(), () -> run(module, variant)))))))));
  }

  /**
   * Tells whether a module runs: every module, or those that the property {@code cloudeko.iam.test.module} names by the
   * simple names of their classes, separated by commas.
   */
  private static boolean selected(ConformanceModule module) {
    String names = System.getProperty("cloudeko.iam.test.module", "");
    return names.isBlank() || List.of(names.split(",")).contains(module.getClass().getSimpleName());
  }

  private void run(ConformanceModule module, Variant variant) throws Exception {
    try (IamFixture iam = new IamFixture(database(variant.database()), variant.transport())) {
      module.run(new Environment(iam, variant));
    }
  }

  /**
   * Gives the running database of a variant: the one that runs, or, after stopping it, the next one.
   */
  private RunningDatabase database(TestDatabase wanted) throws Exception {
    if (wanted != current) {
      close();
      running = wanted.open();
      current = wanted;
    }
    return running;
  }

  private void close() throws Exception {
    if (running != null) {
      running.close();
      current.stop();
      running = null;
      current = null;
    }
  }
}

package dev.cloudeko.iam.conformance.declaration;

import dev.cloudeko.iam.conformance.ConformanceModule;
import dev.cloudeko.iam.conformance.Requirement;
import dev.cloudeko.iam.conformance.Summary;
import dev.cloudeko.iam.conformance.condition.ExpectOneStore;
import dev.cloudeko.iam.conformance.condition.ForgetDeclarations;
import dev.cloudeko.iam.conformance.condition.WriteDeclarationsAtOnce;

@Summary("Declarations written at once before any are each stored, one on the other, with one store of grants.")
final class FirstDeclarationsAtOnce extends ConformanceModule {

  @Override
  protected void run() {
    call(new ForgetDeclarations());
    callAndStopOnFailure(new WriteDeclarationsAtOnce(3), Requirement.DECLARATION_FIRST);
    callAndStopOnFailure(new ExpectOneStore(3), Requirement.DECLARATION_FIRST);
  }
}

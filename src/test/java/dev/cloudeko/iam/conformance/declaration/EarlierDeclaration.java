package dev.cloudeko.iam.conformance.declaration;

import dev.cloudeko.iam.conformance.ConformanceModule;
import dev.cloudeko.iam.conformance.Requirement;
import dev.cloudeko.iam.conformance.Summary;
import dev.cloudeko.iam.conformance.condition.DeclarationChange;
import dev.cloudeko.iam.conformance.condition.ExpectEarlierDeclaration;
import dev.cloudeko.iam.conformance.condition.MakeDeclarationOlder;
import dev.cloudeko.iam.conformance.condition.ReadDeclaration;
import dev.cloudeko.iam.conformance.condition.WriteDeclaration;
import java.time.Duration;

@Summary("An earlier declaration is read back by its id, as it was written.")
final class EarlierDeclaration extends ConformanceModule {

  @Override
  protected void run() {
    call(new ReadDeclaration(""));
    call(new MakeDeclarationOlder(Duration.ofSeconds(1)));
    call(new ReadDeclaration(""));
    call(new WriteDeclaration(DeclarationChange.EDITOR_CREATES));
    callAndStopOnFailure(new ExpectEarlierDeclaration(), Requirement.DECLARATION_READ);
  }
}

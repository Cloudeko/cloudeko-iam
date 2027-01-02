package dev.cloudeko.iam.conformance.declaration;

import dev.cloudeko.iam.conformance.ConformanceModule;
import dev.cloudeko.iam.conformance.Requirement;
import dev.cloudeko.iam.conformance.Summary;
import dev.cloudeko.iam.conformance.condition.DeclarationChange;
import dev.cloudeko.iam.conformance.condition.ExpectLatestDeclaration;
import dev.cloudeko.iam.conformance.condition.MakeDeclarationOlder;
import dev.cloudeko.iam.conformance.condition.ReadDeclaration;
import dev.cloudeko.iam.conformance.condition.WriteDeclaration;
import java.time.Duration;

@Summary("A declaration written after the clock was set back is the latest, and another can follow it.")
final class DeclarationAfterClockChange extends ConformanceModule {

  @Override
  protected void run() {
    call(new ReadDeclaration(""));
    call(new MakeDeclarationOlder(Duration.ofHours(-1)));
    callAndStopOnFailure(new WriteDeclaration(DeclarationChange.EDITOR_CREATES), Requirement.DECLARATION_LATEST);
    callAndStopOnFailure(new ExpectLatestDeclaration(true), Requirement.DECLARATION_LATEST);

    call(new ReadDeclaration(""));
    callAndStopOnFailure(new WriteDeclaration(DeclarationChange.EDITOR_CREATES), Requirement.DECLARATION_LATEST);
    callAndStopOnFailure(new ExpectLatestDeclaration(true), Requirement.DECLARATION_LATEST);
  }
}

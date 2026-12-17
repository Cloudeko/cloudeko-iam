package dev.cloudeko.iam.conformance.declaration;

import static dev.cloudeko.iam.IamFixture.ANNE;

import dev.cloudeko.iam.conformance.ConformanceModule;
import dev.cloudeko.iam.conformance.Requirement;
import dev.cloudeko.iam.conformance.Summary;
import dev.cloudeko.iam.conformance.condition.Check;
import dev.cloudeko.iam.conformance.condition.CreateObject;
import dev.cloudeko.iam.conformance.condition.DeclarationChange;
import dev.cloudeko.iam.conformance.condition.ExpectCheckAnswer;
import dev.cloudeko.iam.conformance.condition.ExpectLatestDeclaration;
import dev.cloudeko.iam.conformance.condition.MakeDeclarationOlder;
import dev.cloudeko.iam.conformance.condition.ReadDeclaration;
import dev.cloudeko.iam.conformance.condition.WriteDeclaration;
import java.time.Duration;

@Summary("The latest declaration is the one that every service reads.")
final class LatestDeclaration extends ConformanceModule {

  @Override
  protected void run() {
    call(new ReadDeclaration(""));
    call(new MakeDeclarationOlder(Duration.ofSeconds(1)));
    callAndStopOnFailure(new WriteDeclaration(DeclarationChange.EDITOR_CREATES), Requirement.DECLARATION_LATEST);
    callAndStopOnFailure(new ExpectLatestDeclaration(true), Requirement.DECLARATION_LATEST);
    call(new CreateObject(ANNE, "acme.dev/Organization:organizations/acme", ""));
    call(new CreateObject(ANNE, "acme.dev/Project:projects/ledger", "acme.dev/Organization:organizations/acme"));
    call(new Check(ANNE, "acme.dev/Project:projects/ledger", "editor"));
    callAndContinueOnFailure(new ExpectCheckAnswer(true), Requirement.DECLARATION_LATEST);
    call(new Check(ANNE, "acme.dev/Project:projects/ledger", "owner"));
    callAndContinueOnFailure(new ExpectCheckAnswer(false), Requirement.DECLARATION_LATEST);
  }
}

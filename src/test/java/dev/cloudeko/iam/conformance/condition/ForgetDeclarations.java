package dev.cloudeko.iam.conformance.condition;

import dev.cloudeko.iam.conformance.Condition;
import dev.cloudeko.iam.conformance.Environment;

/**
 * Deletes every declaration, as if Cloudeko IAM had none yet.
 */
public record ForgetDeclarations() implements Condition {

  @Override
  public void evaluate(Environment environment) throws Exception {
    environment.iam().forgetDeclarations();
  }
}

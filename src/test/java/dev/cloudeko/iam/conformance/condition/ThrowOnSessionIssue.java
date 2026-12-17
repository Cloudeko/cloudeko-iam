package dev.cloudeko.iam.conformance.condition;

import dev.cloudeko.iam.conformance.Condition;
import dev.cloudeko.iam.conformance.Environment;

/**
 * Sets a handler of issued sessions that throws.
 */
public record ThrowOnSessionIssue() implements Condition {

  @Override
  public void evaluate(Environment environment) {
    environment.iam().service.sessionIssueHandler(session -> {
      throw new IllegalStateException("The audit log is full.");
    });
  }
}

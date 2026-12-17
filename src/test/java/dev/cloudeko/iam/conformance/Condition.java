package dev.cloudeko.iam.conformance;

/**
 * One step of a module: an action on Cloudeko IAM, or a check of what Cloudeko IAM did. It reads what the steps before it left in
 * the environment, and leaves what it produces there for the steps after it.
 */
@FunctionalInterface
public interface Condition {

  void evaluate(Environment environment) throws Exception;
}

package dev.cloudeko.iam.conformance.condition;

import static dev.cloudeko.iam.database.RunningDatabase.TIMEOUT;

import dev.cloudeko.iam.access.v1.CreateObjectRequest;
import dev.cloudeko.iam.conformance.Condition;
import dev.cloudeko.iam.conformance.Environment;

/**
 * Makes a resource known under a parent, as a subject. An empty parent is none.
 */
public record CreateObject(String subject, String name, String parent) implements Condition {

  @Override
  public void evaluate(Environment environment) throws Exception {
    environment.iam().access.createObject(CreateObjectRequest.newBuilder().setSubject(subject).setName(name)
        .setParent(parent).build()).await(TIMEOUT);
  }
}

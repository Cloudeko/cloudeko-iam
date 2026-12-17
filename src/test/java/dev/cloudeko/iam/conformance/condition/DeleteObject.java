package dev.cloudeko.iam.conformance.condition;

import static dev.cloudeko.iam.database.RunningDatabase.TIMEOUT;

import dev.cloudeko.iam.access.v1.DeleteObjectRequest;
import dev.cloudeko.iam.conformance.Condition;
import dev.cloudeko.iam.conformance.Environment;

/**
 * Forgets a resource, as a subject.
 */
public record DeleteObject(String subject, String name) implements Condition {

  @Override
  public void evaluate(Environment environment) throws Exception {
    environment.iam().access.deleteObject(DeleteObjectRequest.newBuilder().setSubject(subject).setName(name)
        .build()).await(TIMEOUT);
  }
}

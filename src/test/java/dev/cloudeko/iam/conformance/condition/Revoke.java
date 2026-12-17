package dev.cloudeko.iam.conformance.condition;

import static dev.cloudeko.iam.database.RunningDatabase.TIMEOUT;

import dev.cloudeko.iam.access.v1.DeleteGrantRequest;
import dev.cloudeko.iam.access.v1.Grant;
import dev.cloudeko.iam.conformance.Condition;
import dev.cloudeko.iam.conformance.Environment;

/**
 * Revokes a relation on an object from a grantee, as a subject.
 */
public record Revoke(String subject, String object, String relation, String grantee) implements Condition {

  @Override
  public void evaluate(Environment environment) throws Exception {
    environment.iam().access.deleteGrant(DeleteGrantRequest.newBuilder().setSubject(subject).setGrant(Grant
        .newBuilder().setObject(object).setRelation(relation).setGrantee(grantee)).build()).await(TIMEOUT);
  }
}

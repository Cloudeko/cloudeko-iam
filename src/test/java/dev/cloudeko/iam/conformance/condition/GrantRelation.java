package dev.cloudeko.iam.conformance.condition;

import static dev.cloudeko.iam.database.RunningDatabase.TIMEOUT;

import dev.cloudeko.iam.access.v1.CreateGrantRequest;
import dev.cloudeko.iam.access.v1.Grant;
import dev.cloudeko.iam.conformance.Condition;
import dev.cloudeko.iam.conformance.Environment;
import dev.cloudeko.iam.conformance.Value;

/**
 * Grants a relation on an object to a grantee, as a subject, and leaves the grant.
 */
public record GrantRelation(String subject, String object, String relation, String grantee) implements Condition {

  @Override
  public void evaluate(Environment environment) throws Exception {
    environment.put(Value.GRANT, environment.iam().access.createGrant(CreateGrantRequest.newBuilder()
        .setSubject(subject).setGrant(Grant.newBuilder().setObject(object).setRelation(relation).setGrantee(grantee))
        .build()).await(TIMEOUT));
  }
}

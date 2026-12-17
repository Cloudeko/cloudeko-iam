package dev.cloudeko.iam.conformance.condition;

import static dev.cloudeko.iam.database.RunningDatabase.TIMEOUT;

import dev.cloudeko.iam.access.v1.ListChangesRequest;
import dev.cloudeko.iam.conformance.Condition;
import dev.cloudeko.iam.conformance.Environment;
import dev.cloudeko.iam.conformance.Value;

/**
 * Lists the changes of the grants on the resources of a type, as a subject, and leaves them as object, relation,
 * grantee and operation.
 */
public record ListChanges(String subject, String type) implements Condition {

  @Override
  public void evaluate(Environment environment) throws Exception {
    environment.put(Value.CHANGES, environment.iam().access.listChanges(ListChangesRequest.newBuilder()
        .setSubject(subject).setType(type).build()).await(TIMEOUT).getChangesList().stream().map(change -> change
            .getGrant().getObject() + " " + change.getGrant().getRelation() + " " + change.getGrant().getGrantee() + " "
            + change.getOperation())
        .toList());
  }
}

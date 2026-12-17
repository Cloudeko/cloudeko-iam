package dev.cloudeko.iam.conformance.condition;

import static dev.cloudeko.iam.database.RunningDatabase.TIMEOUT;

import dev.cloudeko.iam.access.v1.ListSubjectsRequest;
import dev.cloudeko.iam.conformance.Condition;
import dev.cloudeko.iam.conformance.Environment;
import dev.cloudeko.iam.conformance.Value;

/**
 * Lists the subjects of a type that have a permission on an object, as a subject, and leaves them sorted.
 */
public record ListSubjects(String subject, String object, String permission, String subjectType)
    implements Condition {

  @Override
  public void evaluate(Environment environment) throws Exception {
    environment.put(Value.SUBJECTS, environment.iam().access.listSubjects(ListSubjectsRequest.newBuilder()
        .setSubject(subject).setObject(object).setPermission(permission).setSubjectType(subjectType).build())
        .await(TIMEOUT).getSubjectsList().stream().sorted().toList());
  }
}

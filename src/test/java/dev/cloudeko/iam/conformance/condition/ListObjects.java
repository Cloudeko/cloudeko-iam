package dev.cloudeko.iam.conformance.condition;

import static dev.cloudeko.iam.database.RunningDatabase.TIMEOUT;

import com.google.protobuf.Struct;
import dev.cloudeko.iam.access.v1.ListObjectsRequest;
import dev.cloudeko.iam.conformance.Condition;
import dev.cloudeko.iam.conformance.Environment;
import dev.cloudeko.iam.conformance.Value;
import java.util.List;

/**
 * Lists the objects of a type that a subject has a permission on, and leaves them.
 */
public record ListObjects(String subject, String type, String permission) implements Condition {

  /**
   * Lists the objects of a type that a subject has a permission on, in a context.
   */
  public static List<String> names(Environment environment, String subject, String type, String permission,
      Struct context) throws Exception {
    return environment.iam().access.listObjects(ListObjectsRequest.newBuilder().setSubject(subject).setType(type)
        .setPermission(permission).setContext(context).build()).await(TIMEOUT).getNamesList();
  }

  @Override
  public void evaluate(Environment environment) throws Exception {
    environment.put(Value.OBJECTS, names(environment, subject, type, permission, Struct.getDefaultInstance()));
  }
}

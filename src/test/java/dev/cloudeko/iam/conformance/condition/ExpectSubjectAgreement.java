package dev.cloudeko.iam.conformance.condition;

import static dev.cloudeko.iam.database.RunningDatabase.TIMEOUT;
import static org.assertj.core.api.Assertions.assertThat;

import com.google.protobuf.Struct;
import dev.cloudeko.iam.access.v1.ListSubjectsRequest;
import dev.cloudeko.iam.conformance.Condition;
import dev.cloudeko.iam.conformance.Environment;
import dev.cloudeko.iam.conformance.Value;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;

/**
 * Lists the users of every relation of every resource of the world, and checks that each list is exactly OpenFGA's.
 */
public record ExpectSubjectAgreement() implements Condition {

  @Override
  public void evaluate(Environment environment) throws Exception {
    AgreementWorld world = environment.get(Value.WORLD);
    Struct time = AgreementWorld.TIMES.getFirst();
    List<String> disagreements = new ArrayList<>();
    for (Map.Entry<String, String> resource : world.resources().entrySet()) {
      for (String relation : world.relations(resource.getValue())) {
        Set<String> expected = world.oracle().users(resource.getKey(), relation, time);
        Set<String> actual = new TreeSet<>(environment.iam().access.listSubjects(ListSubjectsRequest.newBuilder()
            .setSubject(world.admins().get(resource.getKey())).setObject(resource.getKey()).setPermission(relation)
            .setSubjectType("iam.cloudeko.dev/Account").setContext(time).build()).await(TIMEOUT).getSubjectsList());
        if (!actual.equals(expected)) {
          disagreements.add(relation + " " + resource.getKey() + ": Iam " + actual + ", OpenFGA " + expected);
        }
      }
    }
    assertThat(disagreements).isEmpty();
  }
}

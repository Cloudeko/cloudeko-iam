package dev.cloudeko.iam.conformance.condition;

import static dev.cloudeko.iam.database.RunningDatabase.TIMEOUT;
import static org.assertj.core.api.Assertions.assertThat;

import com.google.protobuf.Struct;
import dev.cloudeko.iam.access.v1.CheckRequest;
import dev.cloudeko.iam.conformance.Condition;
import dev.cloudeko.iam.conformance.Environment;
import dev.cloudeko.iam.conformance.Value;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * Checks every relation of every resource of the world, for every principal, at every time, in Cloudeko IAM and in OpenFGA,
 * and checks that the two agree.
 */
public record ExpectCheckAgreement() implements Condition {

  @Override
  public void evaluate(Environment environment) throws Exception {
    AgreementWorld world = environment.get(Value.WORLD);
    List<String> disagreements = new ArrayList<>();
    for (Struct time : AgreementWorld.TIMES) {
      for (Map.Entry<String, String> resource : world.resources().entrySet()) {
        for (String relation : world.relations(resource.getValue())) {
          for (String principal : AgreementWorld.PRINCIPALS) {
            boolean expected = world.oracle().check(principal, resource.getKey(), relation, time);
            boolean actual = environment.iam().access.check(CheckRequest.newBuilder().setSubject(principal)
                .setObject(resource.getKey()).setPermission(relation).setContext(time).build()).await(TIMEOUT)
                .getAllowed();
            if (actual != expected) {
              disagreements.add(principal + " " + relation + " " + resource.getKey() + " at "
                  + time.getFieldsOrThrow("current_time").getStringValue() + ": Iam " + actual + ", OpenFGA "
                  + expected);
            }
          }
        }
      }
    }
    assertThat(disagreements).isEmpty();
  }
}

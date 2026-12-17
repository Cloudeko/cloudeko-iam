package dev.cloudeko.iam.conformance.condition;

import static org.assertj.core.api.Assertions.assertThat;

import dev.cloudeko.iam.access.v1.Grant;
import dev.cloudeko.iam.conformance.Condition;
import dev.cloudeko.iam.conformance.Environment;
import dev.cloudeko.iam.conformance.Value;

/**
 * Checks that the last grant is of a relation on an object to a grantee.
 */
public record ExpectGrant(String object, String relation, String grantee) implements Condition {

  @Override
  public void evaluate(Environment environment) {
    Grant grant = environment.get(Value.GRANT);
    assertThat(grant.getObject()).as("object").isEqualTo(object);
    assertThat(grant.getRelation()).as("relation").isEqualTo(relation);
    assertThat(grant.getGrantee()).as("grantee").isEqualTo(grantee);
  }
}

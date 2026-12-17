package dev.cloudeko.iam.conformance.object;

import dev.cloudeko.iam.conformance.ConformanceModule;
import dev.cloudeko.iam.conformance.Plan;
import java.util.List;
import java.util.function.Supplier;

/**
 * The plan of objects: how resources are made known, forgotten, and listed.
 */
public final class ObjectPlan implements Plan {

  @Override
  public String name() {
    return "objects";
  }

  @Override
  public List<Supplier<ConformanceModule>> modules() {
    return List.<Supplier<ConformanceModule>> of(ParentInheritance::new, ObjectOnce::new, CreatePermission::new,
        ObjectParent::new, ObjectName::new, ObjectNameKept::new, ObjectForgetting::new, ObjectWithChildren::new,
        UnknownObject::new,
        DeletePermission::new, ObjectList::new, ObjectListPermission::new, ObjectOfOwnType::new);
  }
}

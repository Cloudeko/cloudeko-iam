package dev.cloudeko.iam.conformance.rotation;

import dev.cloudeko.iam.conformance.ConformanceModule;
import dev.cloudeko.iam.conformance.Plan;
import java.util.List;
import java.util.function.Supplier;

/**
 * The plan of rotation: versions, schedules, and states.
 */
public final class RotationPlan implements Plan {

  @Override
  public String name() {
    return "rotation";
  }

  @Override
  public List<Supplier<ConformanceModule>> modules() {
    return List.<Supplier<ConformanceModule>> of(KeyRotation::new, ConcurrentRotation::new, OldSigningVersion::new,
        RotationPermission::new,
        RotationPeriod::new, PeriodChange::new, NoRotationPeriod::new, VersionDisabling::new, VersionDestruction::new,
        VerificationOfDisabledVersion::new, PrimaryVersionState::new, VersionStateValue::new, RotationFailure::new,
        ShortPeriod::new, FractionalPeriod::new, LongPeriod::new);
  }
}

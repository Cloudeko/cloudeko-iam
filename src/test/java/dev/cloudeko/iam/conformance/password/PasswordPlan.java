package dev.cloudeko.iam.conformance.password;

import dev.cloudeko.iam.conformance.ConformanceModule;
import dev.cloudeko.iam.conformance.Plan;
import java.util.List;
import java.util.function.Supplier;

/**
 * The plan of passwords: how they sign in, refuse guesses, are enrolled, expire, and are hashed again.
 */
public final class PasswordPlan implements Plan {

  @Override
  public String name() {
    return "passwords";
  }

  @Override
  public List<Supplier<ConformanceModule>> modules() {
    return List.<Supplier<ConformanceModule>> of(PasswordSignIn::new, AddressNormalization::new, WrongPassword::new,
        PasswordStorageFailure::new, WrongPasswordRetry::new, PasswordGuessing::new, UnknownAddress::new,
        PasswordOfOtherAccount::new, PasswordLength::new, PasswordReplacement::new, WrongAnswersAtOnce::new,
        PasswordExpiry::new, PasswordExpiryReplacement::new, PasswordExpiryDate::new, PasswordExpiryPermission::new,
        PasswordExpiryWithoutPassword::new, PasswordExpiryWithoutActivation::new, PasswordExpiryRepetition::new,
        PasswordHashUpgrade::new, PasswordHashUpgradesAtOnce::new);
  }
}

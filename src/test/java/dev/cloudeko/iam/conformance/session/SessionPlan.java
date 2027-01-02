package dev.cloudeko.iam.conformance.session;

import dev.cloudeko.iam.conformance.ConformanceModule;
import dev.cloudeko.iam.conformance.Plan;
import java.util.List;
import java.util.function.Supplier;

/**
 * The plan of sessions: how they are issued, authenticated, read, ended, and purged.
 */
public final class SessionPlan implements Plan {

  @Override
  public String name() {
    return "sessions";
  }

  @Override
  public List<Supplier<ConformanceModule>> modules() {
    return List.<Supplier<ConformanceModule>> of(SessionPrincipal::new, TokenPerSignIn::new,
        AuthenticationWithoutCredential::new, SecretForgery::new,
        SecretBorrowing::new, TokenSyntax::new, SessionIdleLifetime::new, SessionIdleExtension::new, SessionLifetime::new,
        SessionEnd::new, AccountDeletion::new, AccountStorageFailure::new, SessionRead::new, ForeignSessionEnd::new,
        SessionPurge::new, SessionRefresh::new, RefreshReuse::new,
        RefreshOfEndedSession::new, AccessTokenClaims::new, AccessTokenForgery::new, SessionLabels::new,
        SessionTimes::new, SessionList::new, SessionExtension::new, EndedSessionRead::new, IdleSessionRead::new,
        SessionExpiryPurge::new);
  }
}

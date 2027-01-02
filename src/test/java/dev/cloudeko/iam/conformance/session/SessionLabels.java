package dev.cloudeko.iam.conformance.session;

import static dev.cloudeko.iam.IamFixture.ANNE;

import dev.cloudeko.iam.conformance.Requirement;
import dev.cloudeko.iam.conformance.Summary;
import dev.cloudeko.iam.conformance.condition.Authenticate;
import dev.cloudeko.iam.conformance.condition.ExpectSessionLabels;
import dev.cloudeko.iam.conformance.condition.GetSession;
import dev.cloudeko.iam.conformance.condition.Refresh;
import dev.cloudeko.iam.conformance.condition.SignIn;
import java.util.Map;

@Summary("A sign-in and a refresh set labels of a session, and a refresh keeps the labels that it does not name.")
final class SessionLabels extends SessionModule {

  @Override
  protected void run() {
    prepareAnne();
    call(new SignIn(EMAIL, PASSWORD, Map.of("address", "192.0.2.10", "device", "laptop")));
    call(new GetSession(ANNE));
    call(new Authenticate());
    callAndStopOnFailure(new ExpectSessionLabels(Map.of("address", "192.0.2.10", "device", "laptop")),
        Requirement.SESSION_LABELS);
    call(new Refresh(Map.of("address", "192.0.2.20")));
    call(new GetSession(ANNE));
    call(new Authenticate());
    callAndStopOnFailure(new ExpectSessionLabels(Map.of("address", "192.0.2.20", "device", "laptop")),
        Requirement.SESSION_LABELS);
    call(new Refresh());
    call(new GetSession(ANNE));
    call(new Authenticate());
    callAndStopOnFailure(new ExpectSessionLabels(Map.of("address", "192.0.2.20", "device", "laptop")),
        Requirement.SESSION_LABELS);
  }
}

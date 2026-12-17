package dev.cloudeko.iam.conformance.handler;

import dev.cloudeko.iam.conformance.ConformanceModule;
import dev.cloudeko.iam.conformance.Plan;
import java.util.List;
import java.util.function.Supplier;

/**
 * The plan of the handlers that an application gives Cloudeko IAM: interceptors and observers.
 */
public final class HandlerPlan implements Plan {

  @Override
  public String name() {
    return "handlers";
  }

  @Override
  public List<Supplier<ConformanceModule>> modules() {
    return List.<Supplier<ConformanceModule>> of(ExchangeEndInterceptor::new, ExchangeEndRefusal::new,
        ExchangeStartRefusal::new, ExchangeFailureInterceptor::new, StageEndInterceptor::new, InterceptorRemoval::new,
        CodeRefusal::new,
        AccountObservation::new, SessionObservation::new, ThrowingHandler::new);
  }
}

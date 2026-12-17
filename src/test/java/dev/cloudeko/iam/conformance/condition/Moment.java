package dev.cloudeko.iam.conformance.condition;

import dev.cloudeko.iam.ExchangeContext;
import dev.cloudeko.iam.Iam;
import io.vertx.core.Handler;

/**
 * A moment of exchanges that interceptors run at.
 */
public enum Moment {
  START,
  STAGE_END,
  END,
  FAILURE;

  void add(Iam iam, Handler<ExchangeContext> interceptor) {
    switch (this) {
      case START -> iam.addExchangeStartInterceptor(interceptor);
      case STAGE_END -> iam.addStageEndInterceptor(interceptor);
      case END -> iam.addExchangeEndInterceptor(interceptor);
      case FAILURE -> iam.addExchangeFailureInterceptor(interceptor);
    }
  }

  void remove(Iam iam, Handler<ExchangeContext> interceptor) {
    switch (this) {
      case START -> iam.removeExchangeStartInterceptor(interceptor);
      case STAGE_END -> iam.removeStageEndInterceptor(interceptor);
      case END -> iam.removeExchangeEndInterceptor(interceptor);
      case FAILURE -> iam.removeExchangeFailureInterceptor(interceptor);
    }
  }
}

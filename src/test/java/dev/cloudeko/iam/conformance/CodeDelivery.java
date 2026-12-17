package dev.cloudeko.iam.conformance;

/**
 * How a run gets the one-time codes that Cloudeko IAM sends: in the response of the exchange, as Cloudeko IAM gives them without an
 * interceptor, or from an interceptor that takes them, as an application's mail sender would.
 */
public enum CodeDelivery {
  RESPONSE,
  INTERCEPTOR
}

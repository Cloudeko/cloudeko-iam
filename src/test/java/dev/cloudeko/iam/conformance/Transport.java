package dev.cloudeko.iam.conformance;

/**
 * How the clients of a run reach Cloudeko IAM's services: on the event bus, or as gRPC over HTTP/2.
 */
public enum Transport {
  EVENT_BUS,
  HTTP
}

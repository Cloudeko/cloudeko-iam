/**
 * Cloudeko IAM: accounts, keys and who may do what, on Vert.x and a SQL database. The JAR contains cel-java, RE2/J and ANTLR
 * under {@code dev.cloudeko.iam.shaded}, which evaluate the identifier kinds of a declaration, so that they need no
 * modules of their own.
 */
module dev.cloudeko.iam {
  requires transitive io.vertx.core;
  requires transitive io.vertx.grpc.server;
  requires transitive io.vertx.grpc.client;
  requires transitive io.vertx.grpc.common;
  requires transitive io.vertx.sql.client;
  requires transitive io.vertx.auth.oauth2;
  requires transitive com.google.protobuf;
  requires transitive com.google.crypto.tink;
  requires transitive dev.cloudeko.data;
  requires transitive dev.cloudeko.openfga;
  requires dev.cloudeko.aip.api;
  requires dev.cloudeko.database;
  requires dev.cloudeko.data.protobuf;
  requires dev.cloudeko.schema.protobuf;
  requires com.nimbusds.jose.jwt;
  requires org.bouncycastle.provider;
  requires com.webauthn4j.core;
  requires com.google.common;

  exports dev.cloudeko.iam;
  exports dev.cloudeko.iam.schema.v1;
  exports dev.cloudeko.iam.access.v1;
  exports dev.cloudeko.iam.crypto.v1;
  exports dev.cloudeko.iam.authentication.v1;

  opens dev.cloudeko.iam.schema.keys.v1;
  opens dev.cloudeko.iam.schema.authentication.v1;
  opens dev.cloudeko.iam.schema.declaration.v1;
}

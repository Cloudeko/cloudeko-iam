package dev.cloudeko.iam.declaration;

import dev.cloudeko.iam.IamException;
import dev.cloudeko.iam.deployment.Deployment;
import dev.cloudeko.iam.schema.v1.ReadDeclarationRequest;
import dev.cloudeko.iam.schema.v1.ReadDeclarationResponse;
import dev.cloudeko.iam.schema.v1.SchemaGrpcService;
import dev.cloudeko.iam.schema.v1.WriteDeclarationRequest;
import dev.cloudeko.iam.schema.v1.WriteDeclarationResponse;
import io.vertx.core.Future;

/**
 * The service {@code cloudeko.iam.schema.v1.Schema}: the declarations of the types, relations and exchanges of an
 * application.
 *
 * <p>
 * A declaration that breaks a rule fails {@code WriteDeclaration} with {@code INVALID_ARGUMENT}, and one that the
 * options of Cloudeko IAM cannot serve, or that changes a type whose resources Cloudeko IAM knows, with
 * {@code FAILED_PRECONDITION}. {@code ReadDeclaration} fails with {@code NOT_FOUND} for an id that no declaration has,
 * and before the first declaration. Neither method takes a subject.
 */
public final class SchemaEndpoint extends SchemaGrpcService {

  private final Deployment deployment;

  public SchemaEndpoint(Deployment deployment) {
    this.deployment = deployment;
  }

  @Override
  public Future<WriteDeclarationResponse> writeDeclaration(WriteDeclarationRequest request) {
    return Future.<String> future(promise -> deployment.write(request.getDeclaration()).onComplete(promise))
        .map(id -> WriteDeclarationResponse.newBuilder().setId(id).build()).recover(IamException::fail);
  }

  @Override
  public Future<ReadDeclarationResponse> readDeclaration(ReadDeclarationRequest request) {
    return deployment.read(request.getId()).recover(IamException::fail);
  }
}

package dev.cloudeko.iam.conformance.condition;

import dev.cloudeko.iam.authentication.v1.CodeAnswer;
import dev.cloudeko.iam.authentication.v1.Exchange;
import dev.cloudeko.iam.authentication.v1.StartExchangeRequest;
import dev.cloudeko.iam.conformance.Condition;
import dev.cloudeko.iam.conformance.Environment;

/**
 * Verifies an email address of a subject's account, with the code that Cloudeko IAM sends to it.
 */
public record VerifyAddress(String subject, String email) implements Condition {

  @Override
  public void evaluate(Environment environment) throws Exception {
    Exchange exchange = environment.start(StartExchangeRequest.newBuilder().setSubject(subject).setDefinition("verify")
        .setIdentifierKind("email").setIdentifier(email).build());
    environment.answer(CodeAnswer.newBuilder().setCode(environment.code(exchange).getCode()).build());
  }
}

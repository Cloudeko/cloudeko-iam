package dev.cloudeko.iam.conformance.condition;

import static dev.cloudeko.iam.database.RunningDatabase.TIMEOUT;

import com.google.protobuf.Any;
import dev.cloudeko.iam.authentication.v1.Account;
import dev.cloudeko.iam.authentication.v1.AddIdentifierRequest;
import dev.cloudeko.iam.authentication.v1.AuthenticationGrpcClient;
import dev.cloudeko.iam.authentication.v1.ContinueExchangeRequest;
import dev.cloudeko.iam.authentication.v1.CreateAccountRequest;
import dev.cloudeko.iam.authentication.v1.Exchange;
import dev.cloudeko.iam.authentication.v1.PasswordAnswer;
import dev.cloudeko.iam.authentication.v1.StartExchangeRequest;
import dev.cloudeko.iam.conformance.Condition;
import dev.cloudeko.iam.conformance.Environment;
import java.util.UUID;

/**
 * Creates an account with an email address and a password, as its own subject.
 *
 * @param id the id of the account, which is also the id of its subject {@code iam.cloudeko.dev/Account:accounts/id}
 */
public record CreateAccount(String id, String email, String password) implements Condition {

  @Override
  public void evaluate(Environment environment) throws Exception {
    AuthenticationGrpcClient authentication = environment.iam().authentication;
    String subject = "iam.cloudeko.dev/Account:accounts/" + id;
    authentication.createAccount(CreateAccountRequest.newBuilder().setSubject(subject).setAccountId(id)
        .setKind(Account.Kind.HUMAN).build()).await(TIMEOUT);
    authentication.addIdentifier(AddIdentifierRequest.newBuilder().setSubject(subject).setAccount("accounts/" + id)
        .setKind("email").setValue(email).build()).await(TIMEOUT);
    Exchange enrolment = authentication.startExchange(StartExchangeRequest.newBuilder().setSubject(subject)
        .setDefinition("enrol-password").build()).await(TIMEOUT);
    authentication.continueExchange(ContinueExchangeRequest.newBuilder().setExchange(enrolment.getName())
        .setRevision(enrolment.getRevision()).setRequestId(UUID.randomUUID().toString())
        .setAnswer(Any.pack(PasswordAnswer.newBuilder().setPassword(password).build())).build()).await(TIMEOUT);
  }
}

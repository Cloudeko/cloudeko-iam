package dev.cloudeko.iam.declaration;

import static dev.cloudeko.iam.database.RunningDatabase.TIMEOUT;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import com.google.crypto.tink.Aead;
import com.google.crypto.tink.KeysetHandle;
import com.google.crypto.tink.RegistryConfiguration;
import com.google.crypto.tink.aead.PredefinedAeadParameters;
import dev.cloudeko.iam.Acme;
import dev.cloudeko.iam.IamException;
import dev.cloudeko.iam.IamOptions;
import dev.cloudeko.iam.IamTest;
import dev.cloudeko.iam.KeyOptions;
import dev.cloudeko.iam.deployment.Deployment;
import dev.cloudeko.iam.exchange.ExchangeInterceptor;
import dev.cloudeko.iam.observer.LifecycleObserver;
import dev.cloudeko.iam.schema.v1.Declaration;
import dev.cloudeko.iam.schema.v1.Type;
import io.vertx.grpc.common.GrpcStatus;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class OptionsTest extends IamTest {

  private Deployment deployment(IamOptions options) {
    return new Deployment(iam.vertx, iam.database.pool(), iam.database.driver(), iam.openFga, options,
        new ExchangeInterceptor(), new LifecycleObserver<>("accounts"),
        new LifecycleObserver<>("sessions"));
  }

  private static Declaration without(Declaration declaration, String type) {
    Declaration.Builder builder = declaration.toBuilder().clearTypes();
    for (Type kept : declaration.getTypesList()) {
      if (!kept.getName().equals(type)) {
        builder.addTypes(kept);
      }
    }
    return builder.build();
  }

  @Test
  @DisplayName("a declaration with keys needs a root key")
  void root() {
    assertThatThrownBy(() -> deployment(new IamOptions()).write(Acme.declaration()).await(TIMEOUT))
        .isInstanceOfSatisfying(IamException.class, failure -> assertThat(failure.status())
            .isEqualTo(GrpcStatus.FAILED_PRECONDITION));
  }

  @Test
  @DisplayName("a declaration with accounts needs the options of authentication")
  void authentication() throws Exception {
    Aead root = KeysetHandle.generateNew(PredefinedAeadParameters.AES256_GCM).getPrimitive(RegistryConfiguration
        .get(), Aead.class);

    assertThatThrownBy(() -> deployment(new IamOptions().setKeyOptions(new KeyOptions().setRoot(root)))
        .write(Acme.declaration()).await(TIMEOUT))
        .isInstanceOfSatisfying(IamException.class, failure -> assertThat(failure.status())
            .isEqualTo(GrpcStatus.FAILED_PRECONDITION));
    assertThatThrownBy(() -> deployment(iam.options).write(without(Acme.declaration(), "iam.cloudeko.dev/Key"))
        .await(TIMEOUT))
        .isInstanceOfSatisfying(IamException.class, failure -> assertThat(failure.status())
            .isEqualTo(GrpcStatus.FAILED_PRECONDITION));
  }
}

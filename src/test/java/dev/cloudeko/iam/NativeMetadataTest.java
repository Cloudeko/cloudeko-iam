package dev.cloudeko.iam;

import static org.assertj.core.api.Assertions.assertThat;

import io.vertx.core.buffer.Buffer;
import io.vertx.core.json.JsonObject;
import java.io.IOException;
import java.io.InputStream;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class NativeMetadataTest {

  private static final String FOLDER = "/META-INF/native-image/dev.cloudeko/cloudeko-iam/";

  @Test
  @DisplayName("each class of the passkey library that the metadata lists exists")
  void listsClassesThatExist() throws IOException {
    try (InputStream file = NativeMetadataTest.class.getResourceAsStream(FOLDER + "reachability-metadata.json")) {
      assertThat(new JsonObject(Buffer.buffer(file.readAllBytes())).getJsonArray("reflection")).isNotEmpty()
          .allSatisfy(entry -> assertThat(Class.forName(((JsonObject) entry).getString("type"))).isNotNull());
    }
  }

  @Test
  @DisplayName("the JAR has the metadata of the messages of the services and of the tables")
  void listsMessages() {
    assertThat(NativeMetadataTest.class.getResource(FOLDER + "protobuf/reachability-metadata.json")).isNotNull();
    assertThat(NativeMetadataTest.class.getResource(FOLDER + "schema/reachability-metadata.json")).isNotNull();
  }
}

package dev.cloudeko.iam;

import dev.cloudeko.iam.database.RunningDatabase;
import dev.cloudeko.iam.database.TestDatabase;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.TestInstance;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public abstract class IamTest {

  protected IamFixture iam;

  private RunningDatabase database;

  @BeforeAll
  void openDatabase() {
    database = TestDatabase.chosen().open();
  }

  @AfterAll
  void closeDatabase() throws Exception {
    if (database != null) {
      database.close();
    }
  }

  @BeforeEach
  void startIam() throws Exception {
    iam = new IamFixture(database);
  }

  @AfterEach
  void stopIam() throws Exception {
    if (iam != null) {
      iam.close();
    }
  }
}

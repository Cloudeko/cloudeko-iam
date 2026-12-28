package dev.cloudeko.iam.storage;

import static dev.cloudeko.database.expression.Expression.now;
import static dev.cloudeko.database.filter.Filter.and;
import static dev.cloudeko.database.filter.Filter.eq;
import static dev.cloudeko.database.filter.Filter.isNotNull;
import static dev.cloudeko.database.filter.Filter.isNull;
import static dev.cloudeko.database.filter.Filter.lte;
import static dev.cloudeko.database.filter.Filter.or;

import dev.cloudeko.data.Database;
import dev.cloudeko.database.LockMode;
import dev.cloudeko.iam.schema.authentication.v1.Tables;
import io.vertx.core.Future;
import java.util.List;
import java.util.Map;

/**
 * The rows of factors. The database's clock decides when a removed factor, or one that was enrolled and not
 * activated, is purged.
 */
public record FactorBackend(Database database) implements ResourceBackend<Tables.Factor> {

  @Override
  public Tables.Factor prototype() {
    return Tables.Factor.getDefaultInstance();
  }

  /**
   * Removes a factor, if it is still at a revision; its row stays until a purge.
   */
  public Future<Tables.Factor> remove(Tables.Factor factor) {
    return update(factor, Map.of("delete_time", now(), "purge_time", now()), factor.getUid(), factor.getRevision(),
        factor.getName());
  }

  /**
   * Reads the factors of an account that are not removed, and locks them until the transaction ends, so that two
   * removals of factors of one account run one after the other.
   *
   * @param account the name of the account
   * @return the factors
   */
  public Future<List<Tables.Factor>> lockLive(String account) {
    return list(query().where(and(eq("parent", account), isNull("delete_time"))).lock(LockMode.UPDATE));
  }

  /**
   * Makes the active password of an account expire now.
   *
   * @param account the name of the account
   * @return whether the account has an active password
   */
  public Future<Boolean> expirePassword(String account) {
    return execute(update().set("expire_time", now()).where(and(eq("parent", account), eq("kind",
        Tables.Factor.Kind.PASSWORD), eq("state", Tables.Factor.State.ACTIVE), isNull("delete_time"))))
        .map(count -> count > 0);
  }

  /**
   * Tells whether the expiry of a factor has passed.
   */
  public Future<Boolean> isExpired(Tables.Factor factor) {
    return exists(query().where(and(eq("uid", factor.getUid()), lte("expire_time", now()))));
  }

  /**
   * Deletes the rows of factors that were removed, and of pending factors whose purge time passed. A removed factor goes
   * by its delete time being set, not by comparing its purge time with the clock: a database that keeps a time to fewer
   * digits than its clock gives can store a time just after the clock of the next statement.
   *
   * @return the number of rows
   */
  public Future<Long> purge() {
    return execute(delete().where(or(isNotNull("delete_time"), lte("purge_time", now()))));
  }
}

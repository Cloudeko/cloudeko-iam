package dev.cloudeko.iam.storage;

import static dev.cloudeko.database.expression.Expression.add;
import static dev.cloudeko.database.expression.Expression.now;
import static dev.cloudeko.database.filter.Filter.and;
import static dev.cloudeko.database.filter.Filter.eq;
import static dev.cloudeko.database.filter.Filter.gt;
import static dev.cloudeko.database.filter.Filter.isNotNull;
import static dev.cloudeko.database.filter.Filter.isNull;
import static dev.cloudeko.database.filter.Filter.lt;
import static dev.cloudeko.database.filter.Filter.lte;
import static dev.cloudeko.database.filter.Filter.or;

import dev.cloudeko.data.Database;
import dev.cloudeko.database.LockMode;
import dev.cloudeko.database.filter.Filter;
import dev.cloudeko.iam.schema.authentication.v1.Tables;
import io.vertx.core.Future;
import io.vertx.core.json.JsonObject;
import java.time.Duration;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/**
 * The rows of sessions. The database's clock decides when a session expires: it writes the expiries, and every read
 * of a live session compares them with its own time.
 */
public record SessionBackend(Database database) implements ResourceBackend<Tables.Session> {

  @Override
  public Tables.Session prototype() {
    return Tables.Session.getDefaultInstance();
  }

  /**
   * Reads the session of a name, if it is live: not ended, and neither of its lifetimes over.
   */
  public Future<Optional<Tables.Session>> findLive(String name) {
    return first(query().where(and(eq("name", name), live())));
  }

  /**
   * Reads the live sessions of an account, the oldest first.
   */
  public Future<List<Tables.Session>> listLive(String account) {
    return list(query().where(and(eq("parent", account), live())).orderBy("create_time").orderBy("name"));
  }

  /**
   * Extends the idle lifetime of a live session, and sets labels of it. The labels that the call does not name stay.
   * A call that changes no label within an interval of the last extension writes nothing.
   *
   * @return the session as it is then, or empty when it is not live
   */
  public Future<Optional<Tables.Session>> extend(String name, Map<String, String> labels, Duration idleLifetime,
      Duration interval) {
    return database.transaction(tx -> first(query().where(and(eq("name", name), live())).lock(LockMode.UPDATE))
        .compose(found -> {
          if (found.isEmpty()) {
            return Future.succeededFuture(found);
          }
          JsonObject current = new JsonObject(found.get().getLabels());
          JsonObject next = current.copy().mergeIn(new JsonObject(Map.copyOf(labels)));
          Filter session = eq("uid", found.get().getUid());
          return returning(update().set("labels", next.encode()).set("idle_expire_time", add(now(), idleLifetime))
              .where(next.equals(current)
                  ? and(session, lt("idle_expire_time", add(now(), idleLifetime.minus(interval))))
                  : session))
              .map(rows -> rows.stream().findFirst().or(() -> found));
        }));
  }

  /**
   * Ends a session that has not ended.
   *
   * @return the ended row, or empty when it had ended
   */
  public Future<Optional<Tables.Session>> end(String uid) {
    return returning(update().set("delete_time", now()).set("purge_time", now()).where(and(eq("uid", uid),
        isNull("delete_time")))).map(rows -> rows.stream().findFirst());
  }

  /**
   * Ends the live sessions of an account.
   *
   * @return the ended rows
   */
  public Future<List<Tables.Session>> endLive(String account) {
    return returning(update().set("delete_time", now()).set("purge_time", now()).where(and(eq("parent", account),
        live())));
  }

  /**
   * Ends the sessions that expired, because one of their lifetimes is over.
   *
   * @return the ended rows
   */
  public Future<List<Tables.Session>> endExpired() {
    return returning(update().set("delete_time", now()).set("purge_time", now()).where(and(isNull("delete_time"),
        or(lte("expire_time", now()), lte("idle_expire_time", now())))));
  }

  /**
   * Deletes the rows of sessions that ended. An ended session goes by its delete time being set, not by comparing its
   * purge time with the clock: a database that keeps a time to fewer digits than its clock gives can store a time just
   * after the clock of the next statement.
   *
   * @return the number of rows
   */
  public Future<Long> purge() {
    return execute(delete().where(isNotNull("delete_time")));
  }

  private static Filter live() {
    return and(isNull("delete_time"), gt("expire_time", now()), gt("idle_expire_time", now()));
  }
}

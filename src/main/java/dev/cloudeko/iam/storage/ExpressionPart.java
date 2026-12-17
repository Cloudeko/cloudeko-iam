package dev.cloudeko.iam.storage;

import dev.cloudeko.data.Context;
import dev.cloudeko.data.Part;
import dev.cloudeko.database.expression.Expression;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * The part of an insert that writes some fields as expressions that the database computes, such as
 * {@code expire_time} as {@code add(now(), lifetime)}, in place of the values of the row.
 *
 * @param expressions the expressions, by field
 */
record ExpressionPart(Map<String, Expression> expressions) implements Part {

  @Override
  public Map<String, Object> write(Map<String, Object> fields, Context<?> context) {
    Map<String, Object> values = new LinkedHashMap<>(fields);
    values.putAll(expressions);
    return values;
  }
}

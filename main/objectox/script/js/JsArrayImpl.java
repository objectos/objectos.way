/*
 * Copyright (C) 2023-2026 Objectos Software LTDA.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 * http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package objectox.script.js;

import java.util.Objects;
import objectos.script.js.JsAction;
import objectos.script.js.JsArray;
import objectos.script.js.JsObject;

/// Provides the implementation for the `objectos.script.JsArray` API.
public final class JsArrayImpl extends JsObjectImpl implements JsArray {

  public JsArrayImpl(String value) {
    super(value);
  }

  public static JsArray of(String[] values) {
    final JsArrayBuilder builder;
    builder = JsArrayBuilder.js();

    builder.rawAll(values, "values");

    return builder.build();
  }

  public static JsArray raw() {
    return new JsArrayImpl("[]");
  }

  public static JsArray raw(Object v0) {
    return new JsArrayImpl("[" + v0 + "]");
  }

  public static JsArray raw(Object v0, Object v1) {
    return new JsArrayImpl("[" + v0 + "," + v1 + "]");
  }

  public static JsArray raw(Object v0, Object v1, Object v2) {
    return new JsArrayImpl("[" + v0 + "," + v1 + "," + v2 + "]");
  }

  public static JsArray raw(Object v0, Object v1, Object v2, Object v3) {
    return new JsArrayImpl("[" + v0 + "," + v1 + "," + v2 + "," + v3 + "]");
  }

  public static JsArray rawArgs(JsObject[] args) {
    return switch (args.length) {
      case 0 -> raw();

      default -> {
        final StringBuilder sb;
        sb = new StringBuilder();

        sb.append('[');

        final JsObject args0;
        args0 = args[0];

        if (args0 == null) {
          throw new NullPointerException("args[0] == null");
        }

        sb.append(args0);

        for (int idx = 1; idx < args.length; idx++) {
          final JsObject o;
          o = args[idx];

          if (o == null) {
            throw new NullPointerException("args[" + idx + "] == null");
          }

          sb.append(',');

          sb.append(o);
        }

        sb.append(']');

        final String value;
        value = sb.toString();

        yield new JsArrayImpl(value);
      }
    };
  }

  @Override
  public final JsAction forEach(JsAction value) {
    Objects.requireNonNull(value, "value == null");

    final String json;
    json = JsActionImpl.toJson(value);

    final JsArray op;
    op = JsArrayImpl.raw(JsOps.FE, JsOps.Array, json);

    return action(op);
  }

}

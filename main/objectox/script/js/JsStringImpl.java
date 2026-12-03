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

import objectos.script.js.JsArray;
import objectos.script.js.JsObject;
import objectos.script.js.JsString;

/// Provides the implementation for the `objectos.script.JsString` API.
public final class JsStringImpl extends JsObjectImpl implements JsString {

  public JsStringImpl(Object value) {
    super(value);
  }

  public JsStringImpl(JsObject recv, JsArray op) {
    super(recv, op);
  }

  public static JsString of(String s) {
    final String v;
    v = quote(s);

    final JsArray op;
    op = JsArrayImpl.raw(JsOps.JS, v);

    return new JsStringImpl(op);
  }

  public static JsString raw(String s) {
    final String v;
    v = quote(s);

    return new JsStringImpl(v);
  }

  private static String quote(String s) {
    if (s == null) {
      throw new NullPointerException("Cannot quote a null string value");
    }

    // TODO escape json string literal
    return '"' + s + '"';
  }

}

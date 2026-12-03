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

import objectos.html.Id;
import objectos.script.js.JsArray;
import objectos.script.js.JsString;

/// Provides the builder for the `objectos.script.JsArray` API.
public final class JsArrayBuilder {

  private enum Kind {

    JS("""
    ["JS",[\
    """, """
    ]]\
    """),

    RAW("[", "]");

    final String header;

    final String trailer;

    private Kind(String header, String trailer) {
      this.header = header;

      this.trailer = trailer;
    }

  }

  private final Kind kind;

  private final StringBuilder sb = new StringBuilder();

  private JsArrayBuilder(Kind kind) {
    this.kind = kind;

    sb.append(kind.header);
  }

  public static JsArrayBuilder js() {
    return new JsArrayBuilder(Kind.JS);
  }

  public static JsArrayBuilder raw() {
    return new JsArrayBuilder(Kind.RAW);
  }

  public void add(Object o) {
    final int len;
    len = sb.length();

    final int startLen;
    startLen = kind.header.length();

    if (len > startLen) {
      sb.append(',');
    }

    sb.append(o);
  }

  public JsArray build() {
    sb.append(kind.trailer);

    final String value;
    value = sb.toString();

    return new JsArrayImpl(value);
  }

  public void raw(String s, String name) {
    if (s == null) {
      throw new NullPointerException(name + " == null");
    }

    final JsString raw;
    raw = JsStringImpl.raw(s);

    add(raw);
  }

  public void rawAll(String[] values, String name) {
    if (values == null) {
      throw new NullPointerException(name + " == null");
    }

    for (int idx = 0; idx < values.length; idx++) {
      final String v;
      v = values[idx];

      if (v == null) {
        throw new NullPointerException(name + "[" + idx + "] == null");
      }

      final JsString raw;
      raw = JsStringImpl.raw(v);

      add(raw);
    }
  }

  public void rawString(Id id, String name) {
    if (id == null) {
      throw new NullPointerException(name + " == null");
    }

    final String s;
    s = id.value();

    raw(s, name);
  }

  public void rawString(Id id, String name, int index) {
    if (id == null) {
      throw new NullPointerException(name + "[" + index + "] == null");
    }

    final String s;
    s = id.value();

    raw(s, name);
  }

}

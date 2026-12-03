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
package objectos.script;

import objectos.script.js.JsArray;
import objectos.script.js.JsObject;
import objectos.script.js.JsString;
import objectox.script.js.JsArrayImpl;
import objectox.script.js.JsOps;
import objectox.script.js.JsStringImpl;

/// Represents the type of a JS runtime value.
public abstract class JsType<T> {

  private final JsString typeName;

  protected JsType(String typeName) {
    this.typeName = JsStringImpl.raw(typeName);
  }

  public final T as(JsObject value) {
    final JsArray cast;
    cast = JsArrayImpl.raw(JsOps.TY, typeName);

    return create(value, cast);
  }

  public final T invoke(JsObject recv, JsArray op) {
    return create(recv, op);
  }

  public abstract T create(Object value);

  public abstract T create(JsObject recv, JsArray op);

}

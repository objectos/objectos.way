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

public final class JsFunction extends JsObjectImpl {

  private JsFunction(JsArray value) {
    super(value);
  }

  public static JsFunction of(JsAction value) {
    Objects.requireNonNull(value, "value == null");

    final String json;
    json = JsActionImpl.toJson(value);

    final JsArray op;
    op = JsArrayImpl.raw(JsOps.FN, json);

    return new JsFunction(op);
  }

  public static JsFunction of(JsObject value) {
    final JsArray op;
    op = JsArrayImpl.raw(JsOps.FN, value);

    return new JsFunction(op);
  }

}

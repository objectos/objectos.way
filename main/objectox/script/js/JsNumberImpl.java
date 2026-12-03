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
import objectos.script.js.JsNumber;
import objectos.script.js.JsObject;

/// Provides the implementation for the `objectos.script.JsNumber` API.
public final class JsNumberImpl extends JsObjectImpl implements JsNumber {

  public JsNumberImpl(Object value) {
    super(value);
  }

  public JsNumberImpl(JsObject recv, JsArray op) {
    super(recv, op);
  }

  public static JsNumber of(int value) {
    final String n;
    n = Integer.toString(value);

    final JsArray op;
    op = JsArrayImpl.raw(JsOps.JS, n);

    return new JsNumberImpl(op);
  }

  public static JsNumber raw(int value) {
    return new JsNumberImpl(
        Integer.toString(value)
    );
  }

}

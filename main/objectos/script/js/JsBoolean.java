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
package objectos.script.js;

import objectos.script.JsAction;
import objectos.script.JsType;
import objectox.script.js.JsArrayImpl;
import objectox.script.js.JsBooleanImpl;
import objectox.script.js.JsOps;

/// A JS runtime `Boolean` instance.
public sealed interface JsBoolean extends JsObject permits JsBooleanImpl {

  /// Represents the `boolean` JS type.
  JsType<JsBoolean> type = new JsType<>("boolean") {
    @Override
    public final JsBoolean create(Object value) {
      return new JsBooleanImpl(value);
    }

    @Override
    public final JsBoolean create(JsObject recv, JsArray op) {
      return new JsBooleanImpl(recv, op);
    }
  };

  /// The `false` JS boolean literal
  JsBoolean FALSE = new JsBooleanImpl(JsArrayImpl.raw(JsOps.JS, "false"));

  /// The `true` JS boolean literal
  JsBoolean TRUE = new JsBooleanImpl(JsArrayImpl.raw(JsOps.JS, "true"));

  /// Performs an action equivalent to an `if-else` statement on this boolean
  /// value.
  ///
  /// @param onTrue the action to execute if this value is `true`
  /// @param onFalse the action to execute if this value is `false`
  ///
  /// @return an object representing this action
  JsAction test(JsAction onTrue, JsAction onFalse);

}

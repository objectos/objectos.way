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
import objectox.script.js.JsPromiseImpl;

/// A JS runtime `Promise` instance.
public sealed interface JsPromise extends JsObject permits JsPromiseImpl {

  /// Represents the `Promise` JS type.
  JsType<JsPromise> type = new JsType<>("Promise") {
    @Override
    public final JsPromise create(Object value) {
      return new JsPromiseImpl(value);
    }

    @Override
    public final JsPromise create(JsObject recv, JsArray op) {
      return new JsPromiseImpl(recv, op);
    }
  };

  /// Executes the specified action when this promise becomes fulfilled.
  ///
  /// @param value the action to execute
  ///
  /// @return an object representing this action
  JsAction then(JsAction value);

  /// Returns a promise to the specified value to be returned when this promise
  /// becomes fulfilled.
  ///
  /// @param value the value to be returned
  ///
  /// @return a promise to the specified value
  JsPromise then(JsObject value);

}

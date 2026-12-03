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

import objectos.script.JsType;
import objectox.script.js.JsNumberImpl;

/// A JS runtime `Number` instance.
public sealed interface JsNumber extends JsObject permits JsNumberImpl {

  /// Represents the `number` JS type.
  JsType<JsNumber> type = new JsType<>("number") {
    @Override
    public final JsNumber create(Object value) {
      return new JsNumberImpl(value);
    }

    @Override
    public final JsNumber create(JsObject recv, JsArray op) {
      return new JsNumberImpl(recv, op);
    }
  };

  /// Returns a new JS number value for the specified Java int.
  ///
  /// @param value the Java int
  ///
  /// @return a new JS number value
  static JsNumber of(int value) {
    return JsNumberImpl.of(value);
  }

}

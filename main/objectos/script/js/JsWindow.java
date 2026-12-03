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
import objectox.script.js.JsWindowImpl;

/// A JS runtime `Window` instance.
public sealed interface JsWindow extends JsObject permits JsWindowImpl {

  /// Represents the `Window` JS type.
  JsType<JsWindow> type = new JsType<>("Window") {
    @Override
    public final JsWindow create(Object value) {
      return new JsWindowImpl(value);
    }

    @Override
    public final JsWindow create(JsObject recv, JsArray op) {
      return new JsWindowImpl(recv, op);
    }
  };

  /// Returns the `document` property of this window.
  ///
  /// @return the `document` property of this window
  JsDocument document();

  /// Returns the `history` property of this window.
  ///
  /// @return the `history` property of this window
  JsHistory history();

  /// Returns the `location` property of this window.
  ///
  /// @return the `location` property of this window
  JsLocation location();

}

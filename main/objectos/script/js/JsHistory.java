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
import objectox.script.js.JsHistoryImpl;

/// A JS runtime `History` instance.
public sealed interface JsHistory extends JsObject permits JsHistoryImpl {

  /// Represents the `History` JS type.
  JsType<JsHistory> type = new JsType<>("History") {
    @Override
    public final JsHistory create(Object value) {
      return new JsHistoryImpl(value);
    }

    @Override
    public final JsHistory create(JsObject recv, JsArray op) {
      return new JsHistoryImpl(recv, op);
    }
  };

  /// Adds an entry to the browser's history stack.
  ///
  /// @param state object associated with the new history entry
  /// @param unused unused parameter but cannot be omitted
  /// @param url the history entry's URL
  ///
  /// @return an object representing this action
  JsAction pushState(JsObject state, JsString unused, JsString url);

  /// Modifies the current entry of the browser's history stack.
  ///
  /// @param state object associated with the new history entry
  /// @param unused unused parameter but cannot be omitted
  /// @param url the history entry's URL
  ///
  /// @return an object representing this action
  JsAction replaceState(JsObject state, JsString unused, JsString url);

}

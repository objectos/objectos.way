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
import objectox.script.js.JsStringImpl;

/// A JS runtime `String` instance.
public sealed interface JsString extends JsObject permits JsStringImpl {

  /// Represents the `string` JS type.
  JsType<JsString> type = new JsType<>("string") {
    @Override
    public final JsString create(Object value) {
      return new JsStringImpl(value);
    }

    @Override
    public final JsString create(JsObject recv, JsArray op) {
      return new JsStringImpl(recv, op);
    }
  };

  /// Returns a new JS string value for the specified Java string.
  ///
  /// @param s the Java string
  ///
  /// @return a new JS string value
  static JsString of(String s) {
    return JsStringImpl.of(s);
  }

}

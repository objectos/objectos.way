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
import objectox.script.js.JsLocationImpl;

/// A JS runtime `Location` instance.
public sealed interface JsLocation extends JsObject permits JsLocationImpl {

  /// Represents the `Location` JS type.
  JsType<JsLocation> type = new JsType<>("Location") {
    @Override
    public final JsLocation create(Object value) {
      return new JsLocationImpl(value);
    }

    @Override
    public final JsLocation create(JsObject recv, JsArray op) {
      return new JsLocationImpl(recv, op);
    }
  };

  /// Returns the `hash` property of this location.
  ///
  /// @return the `hash` property of this location
  JsString hash();

  /// Returns the `href` property of this location.
  ///
  /// @return the `href` property of this location
  JsString href();

}

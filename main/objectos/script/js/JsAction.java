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

import objectox.script.js.JsActionImpl;

/// Represents an action or a sequence of actions to be executed by the
/// JS runtime.
public sealed interface JsAction permits JsActionImpl {

  /// Returns the JavaScript invocation for executing this action in an HTML
  /// event attribute.
  ///
  /// @return the JavaScript invocation
  @Override
  String toString();

}

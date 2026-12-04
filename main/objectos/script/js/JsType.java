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

import objectox.script.js.JsTypeImpl;

/// Represents the type of a JS runtime value.
///
/// @param <T> the JS runtime type
public sealed interface JsType<T> permits JsTypeImpl {

  /// Performs a conversion of the specified value to this type.
  ///
  /// @param value the value to convert
  ///
  /// @return the converted value
  T as(JsObject value);

  /// Creates a new instance of this type from the specified value.
  ///
  /// @param value the value
  ///
  /// @return a new instance of this type
  T create(Object value);

  /// Invokes an operation and creates a new instance of this type from the
  /// result.
  ///
  /// @param recv the receiver
  /// @param op the operation
  ///
  /// @return a new instance of this type
  T invoke(JsObject recv, JsArray op);

}

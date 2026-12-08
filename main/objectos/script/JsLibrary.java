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
package objectos.script;

import objectos.http.media.Content;
import objectos.http.media.ContentProvider;
import objectox.script.JsLibraryImpl;

/// Represents the source code of the Objectos Script JS library.
public sealed interface JsLibrary extends ContentProvider permits JsLibraryImpl {

  /// Returns the sole instance of this interface.
  ///
  /// @return the sole instance of this interface
  static JsLibrary of() {
    return JsLibraryImpl.of();
  }

  /// Returns the JS library contents as a new `Content` object having the
  /// `text/javascript; charset=utf-8` type.
  ///
  /// @return a newly created `Content` object
  @Override
  Content toContent();

  /// Returns the JS library source code.
  ///
  /// @return the JS library source code
  @Override
  String toString();

}

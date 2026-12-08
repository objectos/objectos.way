/*
 * Copyright (C) 2022-2026 Objectos Software LTDA.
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
package objectox.script;

import objectos.http.media.Content;
import objectos.http.media.ContentType;
import objectos.script.JsLibrary;

/// Provides the implementation for the `objectos.script.JsLibrary` API.
public final class JsLibraryImpl implements JsLibrary {

  private static final JsLibrary INSTANCE = new JsLibraryImpl(
      JsLibraryGenerated.SOURCE
  );

  private final String value;

  private JsLibraryImpl(String value) {
    this.value = value;
  }

  public static JsLibrary of() {
    return INSTANCE;
  }

  @Override
  public final Content toContent() {
    return Content.of(ContentType.TEXT_JAVASCRIPT, value);
  }

  @Override
  public final String toString() {
    return value;
  }

}

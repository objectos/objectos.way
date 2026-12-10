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
package objectox.script.js;

import module java.base;
import objectos.script.js.JsArray;
import objectos.script.js.JsElement;

public abstract class Navigate extends Fetch {

  private final String name;

  private JsArray scroll;

  private JsArray update;

  protected Navigate(String name) {
    this.name = name;
  }

  /// Configures whether the window scroll position should be reset on a
  /// successful response.
  ///
  /// @param value the element to be visible to the user
  public final void scroll(boolean value) {
    if (value) {
      scroll = null;
    } else {
      scroll = JsArrayImpl.raw(JsOps.SO);
    }
  }

  /// Scrolls to the specified element after the content has been updated.
  ///
  /// @param value the element to be visible to the user
  public final void scroll(JsElement value) {
    final JsElement el;
    el = Objects.requireNonNull(value, "value == null");

    scroll = JsArrayImpl.raw(JsOps.SE, el);
  }

  /// The list of elements, given by their `id` attribute values, whose content
  /// should be updated with the server response. Defaults to updating the
  /// `document.body` if not specified.
  ///
  /// @param first the `id` of the first element
  /// @param more the `id` of the additional elements
  public final void update(String first, String... more) {
    final JsArrayBuilder builder;
    builder = JsArrayBuilder.raw();

    builder.add(JsOps.UP);

    builder.raw(first, "first");

    for (int i = 0; i < more.length; i++) {
      final String id;
      id = more[i];

      final String name;
      name = "more[" + i + "]";

      builder.raw(id, name);
    }

    update = builder.build();
  }

  /// Returns a JSON representation of this object.
  ///
  /// @return a JSON representation of this object
  @Override
  public final String toString() {
    return "[\"" + name + "\""
        + addIf(history)
        + addIf(reqHeaders)
        + addIf(scroll)
        + addIf(update) + "]";
  }

  final String addIf(Object op) {
    return op != null ? "," + op : "";
  }

}

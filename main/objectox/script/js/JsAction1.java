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

import java.util.List;
import java.util.stream.Collectors;
import objectos.script.js.JsAction;

/// Provides the implementation for a single `objectos.script.js.JsAction`.
public final class JsAction1 extends JsAction {

  private final Object value;

  public JsAction1(Object value) {
    this.value = value;
  }

  @Override
  public final String toString() {
    if (value instanceof List<?> list) {
      return list.stream().map(Object::toString).collect(Collectors.joining(",", "[\"W1\",", "]"));
    } else {
      return value.toString();
    }
  }

  final String seq() {
    if (value instanceof List<?>) {
      return toString();
    } else {
      return value.toString();
    }
  }

  @Override
  protected final void addTo(List<JsAction1> list) {
    list.add(this);
  }

}

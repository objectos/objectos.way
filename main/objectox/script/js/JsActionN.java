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

/// Provides the implementation for a sequence of `objectos.script.js.JsAction`
/// instances.
public final class JsActionN extends JsActionImpl {

  private final List<JsAction1> values;

  public JsActionN(List<JsAction1> values) {
    this.values = values;
  }

  public final List<JsAction1> values() {
    return values;
  }

  @Override
  final String toJson() {
    final String value;
    value = value();

    return "[" + JsOps.WS + "," + value + "]";
  }

  private String value() {
    return values.stream()
        .map(v -> v.toJson())
        .collect(Collectors.joining(","));
  }

}

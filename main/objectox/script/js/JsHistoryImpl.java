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

import java.util.Objects;
import objectos.script.js.JsAction;
import objectos.script.js.JsArray;
import objectos.script.js.JsHistory;
import objectos.script.js.JsObject;
import objectos.script.js.JsString;

/// Provides the implementation for the `objectos.script.JsHistory` API.
public final class JsHistoryImpl extends JsObjectImpl implements JsHistory {

  public JsHistoryImpl(Object value) {
    super(value);
  }

  public JsHistoryImpl(JsObject recv, JsArray op) {
    super(recv, op);
  }

  @Override
  public final JsAction pushState(JsObject state, JsString unused, JsString url) {
    Objects.requireNonNull(state, "state == null");
    Objects.requireNonNull(unused, "unused == null");
    Objects.requireNonNull(url, "url == null");

    return invoke("History", "pushState", state, unused, url);
  }

  @Override
  public final JsAction replaceState(JsObject state, JsString unused, JsString url) {
    Objects.requireNonNull(state, "state == null");
    Objects.requireNonNull(unused, "unused == null");
    Objects.requireNonNull(url, "url == null");

    return invoke("History", "replaceState", state, unused, url);
  }

}

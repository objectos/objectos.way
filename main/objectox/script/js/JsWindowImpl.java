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

import objectos.script.js.JsArray;
import objectos.script.js.JsDocument;
import objectos.script.js.JsHistory;
import objectos.script.js.JsLocation;
import objectos.script.js.JsObject;
import objectos.script.js.JsWindow;

/// Provides the implementation for the `objectos.script.JsWindow` API.
public final class JsWindowImpl extends JsObjectImpl implements JsWindow {

  public JsWindowImpl(Object value) {
    super(value);
  }

  public JsWindowImpl(JsObject recv, JsArray op) {
    super(recv, op);
  }

  @Override
  public final JsDocument document() {
    final JsObject value;
    value = propUnchecked("document");

    final JsObjectImpl impl;
    impl = (JsObjectImpl) value;

    return impl.asUnchecked(JsDocument.type);
  }

  @Override
  public final JsHistory history() {
    final JsObject value;
    value = propUnchecked("history");

    final JsObjectImpl impl;
    impl = (JsObjectImpl) value;

    return impl.asUnchecked(JsHistory.type);
  }

  @Override
  public final JsLocation location() {
    final JsObject value;
    value = propUnchecked("location");

    final JsObjectImpl impl;
    impl = (JsObjectImpl) value;

    return impl.asUnchecked(JsLocation.type);
  }

}

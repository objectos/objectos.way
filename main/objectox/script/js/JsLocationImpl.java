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
import objectos.script.js.JsLocation;
import objectos.script.js.JsObject;
import objectos.script.js.JsString;

/// Provides the implementation for the `objectos.script.JsLocation` API.
public final class JsLocationImpl extends JsObjectImpl implements JsLocation {

  public JsLocationImpl(Object value) {
    super(value);
  }

  public JsLocationImpl(JsObject recv, JsArray op) {
    super(recv, op);
  }

  @Override
  public final JsString hash() {
    final JsObject value;
    value = prop("Location", "hash");

    final JsObjectImpl impl;
    impl = (JsObjectImpl) value;

    return impl.asUnchecked(JsString.type);
  }

  @Override
  public final JsString href() {
    final JsObject value;
    value = prop("Location", "href");

    final JsObjectImpl impl;
    impl = (JsObjectImpl) value;

    return impl.asUnchecked(JsString.type);
  }

}

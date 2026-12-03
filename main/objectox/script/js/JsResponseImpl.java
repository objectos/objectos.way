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
import objectos.script.js.JsBoolean;
import objectos.script.js.JsObject;
import objectos.script.js.JsPromise;
import objectos.script.js.JsResponse;

/// Provides the implementation for the `objectos.script.JsResponse` API.
public final class JsResponseImpl extends JsObjectImpl implements JsResponse {

  public JsResponseImpl(Object value) {
    super(value);
  }

  public JsResponseImpl(JsObject recv, JsArray op) {
    super(recv, op);
  }

  @Override
  public final JsBoolean ok() {
    return prop("Response", "ok").as(JsBoolean.type);
  }

  @Override
  public final JsPromise text() {
    return invoke(JsPromise.type, "Response", "text");
  }

}

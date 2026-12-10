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

import objectos.script.js.JsAction;
import objectos.script.js.JsArray;
import objectos.script.js.JsNode;
import objectos.script.js.JsObject;
import objectos.script.js.JsString;

/// Provides the implementation for the `objectos.script.JsNode` API.
public non-sealed class JsNodeImpl extends JsObjectImpl implements JsNode {

  public JsNodeImpl(Object value) {
    super(value);
  }

  public JsNodeImpl(JsObject recv, JsArray op) {
    super(recv, op);
  }

  @Override
  public final JsString textContent() {
    return prop("Node", "textContent").as(JsString.type);
  }

  @Override
  public final JsAction textContent(JsString value) {
    return prop("Node", "textContent", value);
  }

}

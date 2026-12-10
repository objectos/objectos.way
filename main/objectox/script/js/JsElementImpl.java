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
import objectos.script.js.JsBoolean;
import objectos.script.js.JsElement;
import objectos.script.js.JsObject;
import objectos.script.js.JsString;

/// Provides the implementation for the `objectos.script.JsElement` API.
public final class JsElementImpl extends JsNodeImpl implements JsElement {

  public static final JsElement TARGET = new JsElementImpl(JsArrayImpl.raw(JsOps.ET));

  public JsElementImpl(Object value) {
    super(value);
  }

  public JsElementImpl(JsObject recv, JsArray op) {
    super(recv, op);
  }

  public static JsElement byId(JsString value) {
    return byId0(value);
  }

  @Override
  public final JsString attr(String name) {
    final String n;
    n = Objects.requireNonNull(name, "name == null");

    final JsString $name;
    $name = JsStringImpl.of(n);

    return attr($name);
  }

  @Override
  public final JsString attr(JsString name) {
    return invoke(JsString.type, "Element", "getAttribute", name);
  }

  @Override
  public final JsAction attr(String name, String value) {
    final String n;
    n = Objects.requireNonNull(name, "name == null");

    final String v;
    v = Objects.requireNonNull(value, "value == null");

    final JsString $name;
    $name = JsStringImpl.of(n);

    final JsString $value;
    $value = JsStringImpl.of(v);

    return attr($name, $value);
  }

  @Override
  public final JsAction attr(JsString name, JsString value) {
    return invoke("Element", "setAttribute", name, value);
  }

  @Override
  public final JsBoolean hasAttribute(String name) {
    final String n;
    n = Objects.requireNonNull(name, "name == null");

    final JsString $name;
    $name = JsStringImpl.of(n);

    return hasAttribute($name);
  }

  @Override
  public final JsBoolean hasAttribute(JsString name) {
    return invoke(JsBoolean.type, "Element", "hasAttribute", name);
  }

  @Override
  public final JsString innerHTML() {
    return prop("Element", "innerHTML").as(JsString.type);
  }

  @Override
  public final JsElement querySelector(JsString selectors) {
    return invoke(JsElement.type, "Element", "querySelector", selectors);
  }

  @Override
  public final JsAction remove() {
    return invoke("Element", "remove");
  }

  @Override
  public final JsAction scrollIntoView() {
    return invoke("Element", "scrollIntoView");
  }

  @Override
  public final JsAction toggleClass(String first, String... more) {
    final JsArrayBuilder arrayBuilder;
    arrayBuilder = JsArrayBuilder.js();

    arrayBuilder.raw(first, "first");

    arrayBuilder.rawAll(more, "more");

    final JsArray array;
    array = arrayBuilder.build();

    final JsObject arg;
    arg = JsObjectImpl.args(0);

    final JsString arg0;
    arg0 = arg.as(JsString.type);

    final JsAction action;
    action = prop("Element", "classList").invoke("DOMTokenList", "toggle", arg0);

    return array.forEach(action);
  }

  private static JsElement byId0(JsObject value) {
    Objects.requireNonNull(value, "value == null");

    final JsArray op;
    op = JsArrayImpl.raw(JsOps.EI, value);

    return new JsElementImpl(op);
  }

}

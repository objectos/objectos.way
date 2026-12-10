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
package objectos.script;

import module java.base;
import objectos.html.Id;
import objectos.script.js.JsAction;
import objectos.script.js.JsArray;
import objectos.script.js.JsDocument;
import objectos.script.js.JsElement;
import objectos.script.js.JsHistory;
import objectos.script.js.JsNumber;
import objectos.script.js.JsObject;
import objectos.script.js.JsPromise;
import objectos.script.js.JsString;
import objectos.script.js.JsWindow;
import objectox.script.js.JsAction1;
import objectox.script.js.JsActionN;
import objectox.script.js.JsArrayImpl;
import objectox.script.js.JsElementImpl;
import objectox.script.js.JsFunction;
import objectox.script.js.JsObjectImpl;
import objectox.script.js.JsOps;
import objectox.script.js.JsStringImpl;

/// The **Objectos Script** main class, part of Objectos HTML.
public final class Js {

  public static final JsAction FOLLOW = new JsAction1(JsArrayImpl.raw(JsOps.FO));

  public static final JsAction NOOP = new JsAction1(JsArrayImpl.raw(JsOps.NO));

  public static final JsAction POPSTATE = new JsAction1(JsArrayImpl.raw(JsOps.PO));

  public static final JsAction SUBMIT = new JsAction1(JsArrayImpl.raw(JsOps.SU));

  /// Sole constructor.
  private Js() {}

  public static JsArray array(String... values) {
    return JsArrayImpl.of(values);
  }

  public static JsObject args(int index) {
    return JsObjectImpl.args(index);
  }

  /// Returns a handle for the element with the specified ID attribute.
  ///
  /// @param value the ID value
  ///
  /// @return the element
  public static JsElement byId(Id value) {
    final String v;
    v = value.value();

    final JsString id;
    id = JsString.of(v);

    return JsElementImpl.byId(id);
  }

  /// Returns a handle for the element with the specified ID attribute.
  ///
  /// @param value the ID value
  ///
  /// @return the element
  public static JsElement byId(JsString value) {
    return JsElementImpl.byId(value);
  }

  /// Returns a handle for the element with the specified ID attribute.
  ///
  /// @param value the ID value
  ///
  /// @return the element
  public static JsElement byId(String value) {
    final String v;
    v = Objects.requireNonNull(value, "value == null");

    final JsString id;
    id = JsString.of(v);

    return JsElementImpl.byId(id);
  }

  /// Returns a reference to the document (provided the global scope is a
  /// `Window`).
  ///
  /// @return the document that the window contains
  public static JsDocument document() {
    return window().document();
  }

  public static JsPromise fetch(JsString resource) {
    final JsObject global;
    global = global();

    final JsObjectImpl impl;
    impl = (JsObjectImpl) global;

    return impl.invokeUnchecked(JsPromise.type, "fetch", resource);
  }

  /// Follows the hyperlink with JavaScript.
  ///
  /// @return an object representing the action
  public static JsAction follow() {
    return FOLLOW;
  }

  /// Follows the hyperlink with JavaScript.
  ///
  /// @param options allows for setting the options
  ///
  /// @return an object representing the action
  public static JsAction follow(Consumer<? super Follow> options) {
    final Follow pojo;
    pojo = new Follow();

    options.accept(pojo);

    return new JsAction1(pojo);
  }

  /// Returns the global scope object. More specifically, it returns the value
  /// of the `globalThis` property.
  ///
  /// @return the global scope object
  public static JsObject global() {
    return JsObjectImpl.global();
  }

  /// Returns a reference to the global `History` instance (provided the global
  /// scope is a `Window`).
  ///
  /// @return a reference to the `History` instance
  public static JsHistory history() {
    return window().history();
  }

  /// Creates an action by concatenating all of the specified individual
  /// actions.
  ///
  /// @param first the first action
  /// @param second the second action
  /// @param more additional actions
  ///
  /// @return an object representing the concatenated action
  public static JsAction of(JsAction first, JsAction second, JsAction... more) {
    final List<JsAction1> list;
    list = new ArrayList<>();

    addTo(first, list);

    addTo(second, list);

    for (int idx = 0; idx < more.length; idx++) {
      addTo(more[idx], list);
    }

    return new JsActionN(
        List.copyOf(list)
    );
  }

  /// The no-op JS action.
  ///
  /// @return the no-op action
  public static JsAction noop() {
    return NOOP;
  }

  /// Creates a JS object literal with the specified name-value pairs.
  ///
  /// @param props the name-value pairs
  ///
  /// @return an object representing the object literal
  public static JsObject object(Object... props) {
    return JsObjectImpl.literal(props);
  }

  /// Handles the `popstate` event.
  ///
  /// @return an object representing the action
  public static JsAction popstate() {
    return POPSTATE;
  }

  /// Invokes the `setTimeout` method with the specified values.
  ///
  /// @param func the action to execute once the timer expires
  /// @param delay the time the timer should wait before the action is executed
  ///
  /// @return an object representing the action
  public static JsAction setTimeout(JsAction func, int delay) {
    final JsObject global;
    global = global();

    final JsObjectImpl impl;
    impl = (JsObjectImpl) global;

    final JsFunction function;
    function = JsFunction.of(func);

    final JsNumber number;
    number = JsNumber.of(delay);

    return impl.invokeUnchecked("setTimeout", function, number);
  }

  /// Submits the form via JS.
  ///
  /// @return an object representing the action
  public static JsAction submit() {
    return SUBMIT;
  }

  /// Follows the hyperlink with JavaScript.
  ///
  /// @param options allows for setting the options
  ///
  /// @return an object representing the action
  public static JsAction submit(Consumer<? super Submit> options) {
    final Submit pojo;
    pojo = new Submit();

    options.accept(pojo);

    return new JsAction1(pojo);
  }

  /// The element which triggered the action.
  ///
  /// @return the element
  public static JsElement target() {
    return JsElementImpl.TARGET;
  }

  /// Throws a new JS `Error` instance with the specified message.
  ///
  /// @param msg the description of the error
  ///
  /// @return an object representing this action
  public static JsAction throwError(JsString msg) {
    Objects.requireNonNull(msg, "msg == null");

    final JsArray op;
    op = JsArrayImpl.raw(JsOps.TE, msg);

    return new JsAction1(op);
  }

  /// Retrieves the named property from the event context.
  ///
  /// @param name the property name
  ///
  /// @return an object representing a JS reference
  public static JsObject var(String name) {
    return JsObjectImpl.var(name);
  }

  /// Stores the specified value to a named property in the event context.
  ///
  /// @param name the property name
  /// @param value the value to store
  ///
  /// @return an object representing this action
  public static JsAction var(String name, JsObject value) {
    Objects.requireNonNull(name, "name == null");
    Objects.requireNonNull(value, "value == null");

    final JsString $name;
    $name = JsStringImpl.raw(name);

    final JsArray op;
    op = JsArrayImpl.raw(JsOps.CW, $name, value);

    return new JsAction1(op);
  }

  /// Returns the global `window` object.
  ///
  /// @return the global `window` object
  public static JsWindow window() {
    return global().as(JsWindow.type);
  }

  private static void addTo(JsAction item, List<JsAction1> list) {
    switch (item) {
      case JsAction1 one -> list.add(one);
      case JsActionN seq -> list.addAll(seq.values());
    }
  }

}

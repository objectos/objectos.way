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

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;
import objectos.script.js.JsAction;
import objectos.script.js.JsArray;
import objectos.script.js.JsNumber;
import objectos.script.js.JsObject;
import objectos.script.js.JsString;
import objectos.script.js.JsType;

/// Provides the implementation for the `objectos.script.JsObject` API.
public non-sealed class JsObjectImpl implements JsObject {

  private final Object value;

  public JsObjectImpl(Object value) {
    this.value = value;
  }

  public JsObjectImpl(JsObject recv, JsArray op) {
    final JsObjectImpl impl;
    impl = (JsObjectImpl) recv;

    value = impl.with(op);
  }

  public static JsObject args(int index) {
    if (index < 0) {
      throw new IllegalArgumentException(
          "index must not be negative"
      );
    }

    final JsNumber $index;
    $index = JsNumberImpl.raw(index);

    final JsArray ref;
    ref = JsArrayImpl.raw(JsOps.AX, $index);

    return new JsObjectImpl(ref);
  }

  public static JsObject global() {
    final JsArray ref;
    ref = JsArrayImpl.raw(JsOps.GR);

    return new JsObjectImpl(ref);
  }

  public static JsObject literal(Object[] props) {
    final int len;
    len = props.length;

    if (len == 0) {
      return new JsObjectImpl("[\"JS\",{}]");
    }

    if (len % 2 != 0) {
      throw new IllegalArgumentException(
          "props must be a sequence of name-value pairs, but got an odd number of elements: props.length=" + len
      );
    }

    final StringBuilder sb;
    sb = new StringBuilder("[\"JS\",{");

    final Set<String> names;
    names = new HashSet<>();

    int idx = 0;

    while (idx < len) {
      final Object maybeName;
      maybeName = props[idx++];

      if (!(maybeName instanceof String name)) {
        throw new IllegalArgumentException(
            "Property name must be a String value, but got: " + maybeName
        );
      }

      if (!names.add(name)) {
        throw new IllegalArgumentException(
            "Duplicate property definition with name: " + name
        );
      }

      if (idx != 1) {
        sb.append(',');
      }

      final JsString $name;
      $name = JsStringImpl.raw(name);

      sb.append($name);

      sb.append(':');

      final Object value;
      value = props[idx++];

      switch (value) {
        case Boolean b -> sb.append(b.toString());

        case Number x -> sb.append(x.toString());

        case String s -> sb.append(JsStringImpl.raw(s));

        default -> throw new IllegalArgumentException("Unexpected value: " + value);
      }
    }

    sb.append("}]");

    final String literal;
    literal = sb.toString();

    return new JsObjectImpl(literal);
  }

  public static JsObject var(String name) {
    Objects.requireNonNull(name, "name == null");

    final JsString $name;
    $name = JsStringImpl.raw(name);

    final JsArray ref;
    ref = JsArrayImpl.raw(JsOps.CR, $name);

    return new JsObjectImpl(ref);
  }

  public final JsAction action(JsArray op) {
    final List<?> combined;
    combined = with(op);

    return new JsAction1(
        combined
    );
  }

  @Override
  public final <T> T as(JsType<T> type) {
    return type.as(this);
  }

  public final <T> T asUnchecked(JsType<T> type) {
    return type.create(value);
  }

  @Override
  public final JsAction invoke(String type, String method, JsObject... args) {
    final JsArray invoke;
    invoke = invoke0(type, method, args);

    return action(invoke);
  }

  @Override
  public final <T> T invoke(JsType<T> returnType, String type, String method, JsObject... args) {
    final JsArray op;
    op = invoke0(type, method, args);

    return returnType.invoke(this, op);
  }

  public final JsAction invokeUnchecked(String method, JsObject... args) {
    final JsString $method;
    $method = JsStringImpl.raw(method);

    final JsArray $args;
    $args = JsArrayImpl.rawArgs(args);

    final JsArray action;
    action = JsArrayImpl.raw(JsOps.IU, $method, $args);

    return action(action);
  }

  public final <T> T invokeUnchecked(JsType<T> returnType, String method, JsObject... args) {
    final JsString $method;
    $method = JsStringImpl.raw(method);

    final JsArray $args;
    $args = JsArrayImpl.rawArgs(args);

    final JsArray action;
    action = JsArrayImpl.raw(JsOps.IU, $method, $args);

    return returnType.invoke(this, action);
  }

  @Override
  public final JsObject prop(String type, String name) {
    Objects.requireNonNull(type, "type == null");
    Objects.requireNonNull(name, "name == null");

    final JsString $type;
    $type = JsStringImpl.raw(type);

    final JsString $name;
    $name = JsStringImpl.raw(name);

    final JsArray op;
    op = JsArrayImpl.raw(JsOps.PR, $type, $name);

    return new JsObjectImpl(
        with(op)
    );
  }

  @Override
  public final JsAction prop(String type, String name, JsObject value) {
    Objects.requireNonNull(type, "type == null");
    Objects.requireNonNull(name, "name == null");
    Objects.requireNonNull(value, "value == null");

    final JsString $type;
    $type = JsStringImpl.raw(type);

    final JsString $name;
    $name = JsStringImpl.raw(name);

    final JsArray op;
    op = JsArrayImpl.raw(JsOps.PW, $type, $name, value);

    return action(op);
  }

  @Override
  public final JsObject propUnchecked(String name) {
    Objects.requireNonNull(name, "name == null");

    final JsString $name;
    $name = JsStringImpl.raw(name);

    final JsArray op;
    op = JsArrayImpl.raw(JsOps.pr, $name);

    return new JsObjectImpl(
        with(op)
    );
  }

  @Override
  public final JsString toJsString() {
    return invokeUnchecked(JsString.type, "toString");
  }

  @Override
  public final String toString() {
    return switch (value) {
      case JsArray single -> single.toString();

      case String s -> s;

      case List<?> list -> list.stream().map(Object::toString).collect(Collectors.joining(",", "[\"W1\",", "]"));

      default -> throw new UnsupportedOperationException(
          "JsObject cannot be used as an argument: " + value.getClass()
      );
    };
  }

  private JsArray invoke0(String type, String method, JsObject... args) {
    Objects.requireNonNull(type, "type == null");
    Objects.requireNonNull(method, "method == null");
    Objects.requireNonNull(args, "args == null");

    final JsString $type;
    $type = JsStringImpl.raw(type);

    final JsString $method;
    $method = JsStringImpl.raw(method);

    final JsArray $args;
    $args = JsArrayImpl.rawArgs(args);

    return JsArrayImpl.raw(JsOps.IV, $type, $method, $args);
  }

  private List<?> with(JsArray op) {
    return switch (value) {
      case JsArray single -> List.of(single, op);

      case String single -> List.of(single, op);

      case List<?> head -> with0(head, op);

      default -> throw new UnsupportedOperationException(
          "JsObject cannot be used as an argument: " + value.getClass()
      );
    };
  }

  private List<?> with0(List<?> head, JsArray op) {
    final List<Object> list;
    list = new ArrayList<>();

    list.addAll(head);

    list.add(op);

    return List.copyOf(list);
  }

}

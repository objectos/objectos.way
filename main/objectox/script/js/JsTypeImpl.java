/*
 * Copyright (C) 2022-2026 Objectos Software LTDA.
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

import java.util.function.BiFunction;
import java.util.function.Function;
import objectos.script.js.JsArray;
import objectos.script.js.JsObject;
import objectos.script.js.JsString;
import objectos.script.js.JsType;

/// Provides the implementation for the `objectos.script.js.JsType` API.
public final class JsTypeImpl<T> implements JsType<T> {

  private final Function<Object, T> factory1;

  private final BiFunction<JsObject, JsArray, T> factory2;

  private final JsString typeName;

  public JsTypeImpl(
      Function<Object, T> factory1,
      BiFunction<JsObject, JsArray, T> factory2,
      String typeName) {
    this.factory1 = factory1;

    this.factory2 = factory2;

    this.typeName = JsStringImpl.raw(typeName);
  }

  @Override
  public final T as(JsObject value) {
    final JsArray cast;
    cast = JsArrayImpl.raw(JsOps.TY, typeName);

    return create(value, cast);
  }

  @Override
  public final T create(Object value) {
    return factory1.apply(value);
  }

  @Override
  public final T invoke(JsObject recv, JsArray op) {
    return create(recv, op);
  }

  private T create(JsObject recv, JsArray op) {
    return factory2.apply(recv, op);
  }

}

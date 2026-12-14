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

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.expectThrows;

import objectos.script.js.JsAction;
import objectos.script.js.JsArray;
import objectos.script.js.JsBoolean;
import objectos.script.js.JsPromise;
import objectos.script.js.JsString;
import org.testng.annotations.Test;

public class JsActionTest {

  @Test
  public void forEachNestedAction() {
    final JsArray array;
    array = Js.array("a", "b");

    final JsAction seq;
    seq = Js.of(Js.noop(), Js.noop());

    final JsAction action;
    action = array.forEach(seq);

    assertEquals(
        action.toString(),

        """
        way.on(event,["W1",["JS",["a","b"]],["FE","Array",["WS",["NO"],["NO"]]]])"""
    );
  }

  @Test
  public void forEachNull() {
    final JsArray array;
    array = Js.array("a");

    final NullPointerException thrown;
    thrown = expectThrows(NullPointerException.class, () -> array.forEach(null));

    assertEquals(thrown.getMessage(), "value == null");
  }

  @Test
  public void promiseThenNestedAction() {
    final JsString url;
    url = JsString.of("/test");

    final JsPromise promise;
    promise = Js.fetch(url);

    final JsAction seq;
    seq = Js.of(Js.noop(), Js.noop());

    final JsAction action;
    action = promise.then(seq);

    assertEquals(
        action.toString(),

        """
        way.on(event,["W1",["GR"],["IU","fetch",[["JS","/test"]]],["IV","Promise","then",[["FN",["WS",["NO"],["NO"]]]]]])"""
    );
  }

  @Test
  public void promiseThenNull() {
    final JsString url;
    url = JsString.of("/test");

    final JsPromise promise;
    promise = Js.fetch(url);

    final NullPointerException thrown;
    thrown = expectThrows(NullPointerException.class, () -> promise.then((JsAction) null));

    assertEquals(thrown.getMessage(), "value == null");
  }

  @Test
  public void setTimeoutNestedAction() {
    final JsAction seq;
    seq = Js.of(Js.noop(), Js.noop());

    final JsAction action;
    action = Js.setTimeout(seq, 100);

    assertEquals(
        action.toString(),

        """
        way.on(event,["W1",["GR"],["IU","setTimeout",[["FN",["WS",["NO"],["NO"]]],["JS",100]]]])"""
    );
  }

  @Test
  public void setTimeoutNull() {
    final NullPointerException thrown;
    thrown = expectThrows(NullPointerException.class, () -> Js.setTimeout(null, 100));

    assertEquals(thrown.getMessage(), "value == null");
  }

  @Test
  public void testCase01() {
    assertEquals(
        Js.noop().toString(),
        """
        way.on(event,["NO"])"""
    );
  }

  @Test
  public void testCase02() {
    assertEquals(
        Js.of(Js.noop(), Js.noop()).toString(),

        """
        way.on(event,["WS",["NO"],["NO"]])"""
    );
  }

  @Test
  public void testCase03() {
    assertEquals(
        Js.of(Js.of(Js.noop(), Js.noop()), Js.noop()).toString(),

        """
        way.on(event,["WS",["NO"],["NO"],["NO"]])"""
    );
  }

  @Test
  public void testNestedAction() {
    final JsAction onTrue;
    onTrue = Js.of(Js.noop(), Js.noop());

    final JsAction onFalse;
    onFalse = Js.noop();

    final JsAction action;
    action = JsBoolean.TRUE.test(onTrue, onFalse);

    assertEquals(
        action.toString(),

        """
        way.on(event,["W1",["JS",true],["IF",["WS",["NO"],["NO"]],["NO"]]])"""
    );
  }

  @Test
  public void testNull() {
    final JsAction noop;
    noop = Js.noop();

    final NullPointerException thrown1;
    thrown1 = expectThrows(NullPointerException.class, () -> JsBoolean.TRUE.test(null, noop));

    assertEquals(thrown1.getMessage(), "onTrue == null");

    final NullPointerException thrown2;
    thrown2 = expectThrows(NullPointerException.class, () -> JsBoolean.TRUE.test(noop, null));

    assertEquals(thrown2.getMessage(), "onFalse == null");
  }

}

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

import objectos.script.js.JsWindow;
import org.testng.annotations.Test;

public class JsObjectTest {

  @Test
  public void args() {
    assertEquals(
        Js.args(0).toString(),

        """
        ["AX",0]"""
    );

    assertEquals(
        Js.args(1).toString(),

        """
        ["AX",1]"""
    );
  }

  @Test
  public void argsNegative() {
    final IllegalArgumentException thrown;
    thrown = expectThrows(IllegalArgumentException.class, () -> Js.args(-1));

    assertEquals(thrown.getMessage(), "index must not be negative");
  }

  @Test
  public void as() {
    assertEquals(
        Js.global().as(JsWindow.type).toString(),

        """
        ["W1",["GR"],["TY","Window"]]"""
    );
  }

  @Test
  public void invoke() {
    assertEquals(
        Js.global().invoke("Window", "foo").toString(),

        """
        way.on(event,["W1",["GR"],["IV","Window","foo",[]]])"""
    );
  }

  @Test
  public void invokeWithArgs() {
    assertEquals(
        Js.global().invoke("Window", "foo", Js.var("x")).toString(),

        """
        way.on(event,["W1",["GR"],["IV","Window","foo",[["CR","x"]]]])"""
    );
  }

  @Test
  public void literalDuplicateName() {
    final IllegalArgumentException thrown;
    thrown = expectThrows(IllegalArgumentException.class, () -> Js.object("a", 1, "a", 2));

    assertEquals(thrown.getMessage(), "Duplicate property definition with name: a");
  }

  @Test
  public void literalEmpty() {
    assertEquals(
        Js.object().toString(),

        """
        ["JS",{}]"""
    );
  }

  @Test
  public void literalName() {
    final IllegalArgumentException thrown;
    thrown = expectThrows(IllegalArgumentException.class, () -> Js.object(1, 2));

    assertEquals(thrown.getMessage(), "Property name must be a String value, but got: 1");
  }

  @Test
  public void literalOddNumberOfProps() {
    final IllegalArgumentException thrown;
    thrown = expectThrows(IllegalArgumentException.class, () -> Js.object("a"));

    assertEquals(
        thrown.getMessage(),

        "props must be a sequence of name-value pairs, but got an odd number of elements: props.length=1"
    );
  }

  @Test
  public void literalPairs() {
    assertEquals(
        Js.object("a", 1).toString(),

        """
        ["JS",{"a":1}]"""
    );

    assertEquals(
        Js.object("a", true).toString(),

        """
        ["JS",{"a":true}]"""
    );

    assertEquals(
        Js.object("a", "b").toString(),

        """
        ["JS",{"a":"b"}]"""
    );

    assertEquals(
        Js.object("a", 1, "b", 2).toString(),

        """
        ["JS",{"a":1,"b":2}]"""
    );
  }

  @Test
  public void literalValue() {
    final IllegalArgumentException thrown;
    thrown = expectThrows(IllegalArgumentException.class, () -> Js.object("a", 'b'));

    assertEquals(thrown.getMessage(), "Unexpected value: b");
  }

  @Test
  public void prop() {
    assertEquals(
        Js.global().prop("Window", "document").toString(),

        """
        ["W1",["GR"],["PR","Window","document"]]"""
    );
  }

  @Test
  public void propSet() {
    assertEquals(
        Js.global().prop("Window", "name", Js.var("x")).toString(),

        """
        way.on(event,["W1",["GR"],["PW","Window","name",["CR","x"]]])"""
    );
  }

  @Test
  public void propUnchecked() {
    assertEquals(
        Js.global().propUnchecked("document").toString(),

        """
        ["W1",["GR"],["pr","document"]]"""
    );
  }

  @Test
  public void toJsString() {
    assertEquals(
        Js.global().toJsString().toString(),

        """
        ["W1",["GR"],["IU","toString",[]]]"""
    );
  }

  @Test
  public void varName() {
    assertEquals(
        Js.var("x").toString(),

        """
        ["CR","x"]"""
    );
  }

  @Test
  public void varNull() {
    final NullPointerException thrown;
    thrown = expectThrows(NullPointerException.class, () -> Js.var(null));

    assertEquals(thrown.getMessage(), "name == null");
  }

}

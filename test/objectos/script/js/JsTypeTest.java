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
package objectos.script.js;

import static org.testng.Assert.assertEquals;

import objectos.script.Js;
import org.testng.annotations.Test;

public class JsTypeTest {

  @Test
  public void as() {
    assertEquals(
        Js.global().as(JsString.type).toString(),

        """
        ["W1",["GR"],["TY","string"]]"""
    );
  }

  @Test
  public void create() {
    assertEquals(
        JsString.type.create("a").toString(),

        "a"
    );
  }

  @Test
  public void invoke() {
    assertEquals(
        Js.global().invoke(JsBoolean.type, "Window", "foo").toString(),

        """
        ["W1",["GR"],["IV","Window","foo",[]]]"""
    );
  }

}

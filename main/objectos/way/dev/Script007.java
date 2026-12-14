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
package objectos.way.dev;

import module objectos.way;
import objectos.css.CssSource;
import objectos.script.Js;

/*

Test case 007

- event: click
- Script.arr
- JsArray.forEach

*/
@CssSource
public final class Script007 extends AbstractDevScript {

  public static final JsAction ACTION = Js.array("el-1", "el-3").forEach(
      Js.byId(Js.args(0).as(JsString.type)).remove()
  );

  @Override
  final void renderBody() {
    div(
        css("""
        display:flex
        flex-direction:column
        gap:16rx
        """),

        button(
            id("click-me"),
            onclick(ACTION.toString()),
            text("Click me"),
            type("button")
        ),

        div(id("el-1"), text("Div 1")),

        div(id("el-2"), text("Div 2")),

        div(id("el-3"), text("Div 3"))
    );
  }

}

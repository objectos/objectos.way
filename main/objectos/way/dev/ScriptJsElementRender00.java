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

import objectos.css.CssSource;
import objectos.http.Request;
import objectos.http.Result;
import objectos.script.Js;
import objectos.script.js.JsAction;

/*

- JsElement
- action: render

*/
@CssSource
public final class ScriptJsElementRender00 extends AbstractDevScript {

  public static final JsAction ACTION = Js.byId("subject").render("/script/element/render/00?after=true");

  private boolean before;

  @Override
  public final Result handle(Request http) {
    before = http.queryParam("after") == null;

    return super.handle(http);
  }

  @Override
  final void renderHead() {
    if (before) {
      super.renderHead();
    }
  }

  @Override
  final String documentTitle() {
    return before ? "Before" : "After";
  }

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

        div(
            id("subject"),

            text(before ? "Before" : "After")
        )
    );
  }

}

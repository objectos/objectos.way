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

- event: click
- action: navigate
- options: scroll(element)

*/
@CssSource
public final class ScriptFollow02 extends AbstractDevScript {

  public static final JsAction ACTION = Js.follow(opts -> opts.scroll(Js.byId("click-me")));

  private boolean initial;

  @Override
  public final Result handle(Request http) {
    initial = http.queryParam("next") == null;

    return super.handle(http);
  }

  @Override
  final void renderBody() {
    div(
        css("""
        display:flex
        flex-direction:column
        gap:16rx
        height:200vh
        justify-content:space-between
        """),

        div(
            id("subject"),

            text(initial ? "Before" : "After")
        ),

        a(
            id("click-me"),
            onclick(ACTION.toString()),
            href("/script/follow/02?next=true"),
            text("Click me")
        )
    );
  }

}

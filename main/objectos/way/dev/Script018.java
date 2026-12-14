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
import objectos.http.media.Content;
import objectos.http.media.ContentType;
import objectos.script.Js;
import objectos.script.js.JsAction;
import objectos.script.js.JsResponse;
import objectos.script.js.JsString;

/*

Test case 018

- event: click
- action: fetch

*/
@CssSource
public final class Script018 extends AbstractDevScript {

  public static final JsAction ACTION = Js.fetch(Js.target().attr("href"))
      .then(Js.args(0).as(JsResponse.type).text())
      .then(Js.byId("subject").textContent(Js.args(0).as(JsString.type)));

  private String next;

  private String path;

  @Override
  public final Result handle(Request req) {
    next = req.queryParam("next");

    if (next != null) {
      return Content.of(ContentType.TEXT_PLAIN, next);
    } else {
      path = req.path();

      return super.handle(req);
    }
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
            href(path + "?next=After"),
            text("Click me"),
            type("button")
        ),

        div(id("subject"), text("Before"))
    );
  }

}

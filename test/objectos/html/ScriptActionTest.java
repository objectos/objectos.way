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
package objectos.html;

import static org.testng.Assert.assertEquals;

import org.testng.annotations.Test;

public class ScriptActionTest {

  @Test(description = "ScriptAction.toString() is used as the onclick attribute value")
  public void onclickShouldUseToString() {
    final ScriptAction action;
    action = new ScriptAction() {
      @Override
      public String toString() {
        return "[\"NO\"]";
      }
    };

    final Markup markup;
    markup = Markup.of();

    markup.div(
        markup.onclick(action)
    );

    final Html html;
    html = markup.compile();

    assertEquals(html.toString(), """
    <div onclick='way.on(event,["NO"])'></div>
    """);
  }

}

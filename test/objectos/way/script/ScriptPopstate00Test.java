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
package objectos.way.script;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import static org.testng.Assert.assertEquals;
import objectos.way.Y;
import objectos.way.dev.ScriptPopstate00;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

@Listeners(Y.class)
public class ScriptPopstate00Test {

  @Test
  public void action() {
    assertEquals(
        ScriptPopstate00.ACTION.toString(),

        """
        way.on(event,["PO"])"""
    );
  }

  @Test
  public void live() {
    try (var page = Y.page()) {
      page.navigate("/script/popstate/00");

      var clickMe = page.locator("#click-me");
      var step = page.locator("#step");
      var way = page.locator("#wayRequest");

      assertThat(step).hasText("0");
      assertThat(way).hasText("false");

      clickMe.click();

      assertThat(step).hasText("1");
      assertThat(way).hasText("true");

      clickMe.click();

      assertThat(step).hasText("2");
      assertThat(way).hasText("true");

      page.goBack();

      assertThat(step).hasText("1");
      assertThat(way).hasText("true");

      page.goBack();

      assertThat(step).hasText("0");
      assertThat(way).hasText("true");
    }
  }

}

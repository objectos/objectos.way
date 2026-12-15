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
import objectos.way.dev.ScriptSubmit00;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

@Listeners(Y.class)
public class ScriptSubmit00Test {

  @Test
  public void action() {
    assertEquals(
        ScriptSubmit00.ACTION.toString(),

        """
        way.on(event,["SU"])"""
    );
  }

  @Test
  public void live() {
    try (var page = Y.page()) {
      page.navigate("/script/submit/00");

      var input0 = page.locator("#input0");
      var clickMe = page.locator("#click-me");
      var subject = page.locator("#subject");
      var url = page.url();

      clickMe.scrollIntoViewIfNeeded();

      assertThat(clickMe).isInViewport();
      assertThat(subject).not().isInViewport();
      assertThat(subject).hasText("Before");

      input0.fill("text0");

      clickMe.click();

      assertThat(clickMe).not().isInViewport();
      assertThat(subject).isInViewport();
      assertThat(subject).hasText("input0=text0:true");
      assertEquals(page.url(), url + "/after?input0=text0&wayRequest=true");
    }
  }

}

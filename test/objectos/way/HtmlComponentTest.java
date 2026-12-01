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
package objectos.way;

import static org.testng.Assert.assertEquals;

import objectos.html.Component;
import objectos.http.Result;
import objectos.http.media.ContentProvider;
import objectos.lang.Testable;
import org.testng.annotations.Test;

public class HtmlComponentTest {

  @Test(description = "Component is not an HTTP result nor a Testable")
  public void api() {
    assertEquals(ContentProvider.class.isAssignableFrom(Component.class), false);

    assertEquals(Result.class.isAssignableFrom(Component.class), false);

    assertEquals(Testable.class.isAssignableFrom(Component.class), false);
  }

}

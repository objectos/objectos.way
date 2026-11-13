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
package objectos.http.media;

import static org.testng.Assert.assertEquals;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class MediaTypeTest {

  @DataProvider
  public Object[][] fullTypeProvider() {
    return new Object[][] {
        {MediaType.APPLICATION_OCTET_STREAM, "application/octet-stream"},
        {MediaType.IMAGE_JPEG, "image/jpeg"},
        {MediaType.IMAGE_PNG, "image/png"},
        {MediaType.IMAGE_WEBP, "image/webp"},
        {MediaType.IMAGE_AVIF, "image/avif"},
        {MediaType.IMAGE_GIF, "image/gif"},
        {MediaType.IMAGE_SVG, "image/svg+xml"},
        {MediaType.TEXT_CSS, "text/css; charset=utf-8"},
        {MediaType.TEXT_HTML, "text/html; charset=utf-8"},
        {MediaType.TEXT_JAVASCRIPT, "text/javascript; charset=utf-8"},
        {MediaType.TEXT_PLAIN, "text/plain; charset=utf-8"},
        {MediaType.TEXT_XML, "text/xml"}
    };
  }

  @Test(dataProvider = "fullTypeProvider")
  public void fullType(MediaType subject, String expected) {
    assertEquals(subject.fullType(), expected);
  }

  @DataProvider
  public Object[][] ofProvider() {
    return new Object[][] {
        {"application/json"},
        {"text/html"},
        {"text/csv; charset=iso-8859-1"}
    };
  }

  @Test(dataProvider = "ofProvider")
  public void of(String fullType) {
    final MediaType subject;
    subject = MediaType.of(fullType);

    assertEquals(subject.fullType(), fullType);
  }

}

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

import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class ContentTypeTest {

  @DataProvider
  public Object[][] fullTypeProvider() {
    return new Object[][] {
        {ContentType.APPLICATION_OCTET_STREAM, "application/octet-stream"},
        {ContentType.APPLICATION_XML, "application/xml"},
        {ContentType.IMAGE_JPEG, "image/jpeg"},
        {ContentType.IMAGE_PNG, "image/png"},
        {ContentType.IMAGE_WEBP, "image/webp"},
        {ContentType.IMAGE_AVIF, "image/avif"},
        {ContentType.IMAGE_GIF, "image/gif"},
        {ContentType.IMAGE_SVG, "image/svg+xml"},
        {ContentType.TEXT_CSS, "text/css; charset=utf-8"},
        {ContentType.TEXT_HTML, "text/html; charset=utf-8"},
        {ContentType.TEXT_JAVASCRIPT, "text/javascript; charset=utf-8"},
        {ContentType.TEXT_PLAIN, "text/plain; charset=utf-8"}
    };
  }

  @Test(dataProvider = "fullTypeProvider")
  public void fullType(ContentType subject, String expected) {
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
    final ContentType subject;
    subject = ContentType.of(fullType);

    assertEquals(subject.fullType(), fullType);
  }

  @DataProvider
  public Object[][] charsetOrProvider() {
    return new Object[][] {
        {ContentType.TEXT_HTML, StandardCharsets.US_ASCII, StandardCharsets.UTF_8},
        {ContentType.APPLICATION_XML, StandardCharsets.UTF_8, StandardCharsets.UTF_8},
        {ContentType.of("text/csv; charset=iso-8859-1"), StandardCharsets.UTF_8, StandardCharsets.ISO_8859_1},
        {ContentType.of("text/html"), StandardCharsets.UTF_8, StandardCharsets.UTF_8},
        {ContentType.of("application/json"), StandardCharsets.UTF_8, StandardCharsets.UTF_8}
    };
  }

  @Test(dataProvider = "charsetOrProvider")
  public void charsetOr(ContentType subject, Charset defaultValue, Charset expected) {
    assertEquals(subject.charsetOr(defaultValue), expected);
  }

  @Test(expectedExceptions = NullPointerException.class)
  public void charsetOrNullDefault() {
    ContentType.APPLICATION_XML.charsetOr(null);
  }

}

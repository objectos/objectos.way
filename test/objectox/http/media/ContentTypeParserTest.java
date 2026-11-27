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
package objectox.http.media;

import static org.testng.Assert.assertEquals;

import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import objectos.http.media.ContentType;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class ContentTypeParserTest {

  @DataProvider
  public Object[][] validProvider() {
    return new Object[][] {
        {"t/s", "min valid"},
        {"application/octet-stream", "regular"},
        {"text/html; charset=utf-8", "with parameters"},
        {"text/html  ;  charset=utf-8", "with parameters"},
        {"text/html;p=v", "with parameters"},
        {"image/png; charset=utf-8", "non-text with parameters"},
        {"image/png; p=v", "non-text with parameters without charset"}
    };
  }

  @Test(dataProvider = "validProvider")
  public void valid(String fullType, String description) {
    final ContentTypeParser parser;
    parser = new ContentTypeParser(fullType);

    final ContentType contentType;
    contentType = parser.parse();

    assertEquals(contentType.fullType(), fullType);
  }

  @DataProvider
  public Object[][] invalidProvider() {
    return new Object[][] {
        {"", "Type must not be empty"},
        {"text_html", "Type must define a subtype"},
        {"/html", "Type must not be empty"},
        {"text/", "Subtype must not be empty"},
        {"text/html/html", "Subtype may only contain ALPHA, DIGIT, and the characters !#$&-^_.+, but found '/'"},
        {"text/html<", "Subtype may only contain ALPHA, DIGIT, and the characters !#$&-^_.+, but found '<'"},
        {" ", "Type must begin with ALPHA or DIGIT, but found ' '"},
        {"image/png ", "Trailing whitespace is not allowed"},
        {"image/png &", "Expected the ';' character but found '&' instead"},
        {"text/html &", "Expected the ';' character but found '&' instead"},
        {"text/html; charset=utf-8; charset=iso-8859-1", "Multiple charset parameters are not allowed"},
        {"text/html; charset=does-not-exist", "Invalid charset parameter value: does-not-exist"}
    };
  }

  @Test(dataProvider = "invalidProvider")
  public void invalid(String fullType, String message) {
    try {
      final ContentTypeParser parser;
      parser = new ContentTypeParser(fullType);

      parser.parse();

      Assert.fail("It should have thrown");
    } catch (IllegalArgumentException expected) {
      assertEquals(expected.getMessage(), message);
    }
  }

  @DataProvider
  public Object[][] charsetProvider() {
    return new Object[][] {
        {"text/html; charset=utf-8", StandardCharsets.UTF_8},
        {"text/html; charset=iso-8859-1", StandardCharsets.ISO_8859_1},
        {"text/html; CHARSET=UTF-8", StandardCharsets.UTF_8},
        {"text/html; charset=utf-8; foo=bar", StandardCharsets.UTF_8},
        {"text/html", StandardCharsets.US_ASCII},
        {"text/html; p=v", StandardCharsets.US_ASCII},
        {"application/json", StandardCharsets.US_ASCII},
        {"image/png; charset=utf-8", StandardCharsets.UTF_8},
        {"image/png; p=v", StandardCharsets.US_ASCII}
    };
  }

  @Test(dataProvider = "charsetProvider")
  public void charset(String fullType, Charset expected) {
    final ContentTypeParser parser;
    parser = new ContentTypeParser(fullType);

    final ContentType contentType;
    contentType = parser.parse();

    final Charset result;
    result = contentType.charsetOr(StandardCharsets.US_ASCII);

    assertEquals(result, expected);
  }

  @Test(expectedExceptions = NullPointerException.class)
  public void charsetOrNullDefault() {
    ContentType.APPLICATION_XML.charsetOr(null);
  }

}

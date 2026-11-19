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
import java.util.ArrayList;
import java.util.List;
import objectos.http.media.ContentType;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class ContentTypeParserTest {

  private static final String ALPHA = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ";

  private static final String DIGIT = "0123456789";

  private static final String TOKEN_CHARS = "!#$&-^_.+";

  private static final String VALID_FIRST = ALPHA + DIGIT;

  private static final String VALID_REST = VALID_FIRST + TOKEN_CHARS;

  @DataProvider
  public Object[][] parseTypeInvalidProvider() {
    return new Object[][] {
        {"", "Type must not be empty"},
        {"/sub", "Type must not be empty"},
        {"text", "Type must define a subtype"},
        {"text_html", "Type must define a subtype"},
        {"a", "Type must define a subtype"},
        {"!foo/sub", "Type must begin with ALPHA or DIGIT, but found '!'"},
        {"#foo/sub", "Type must begin with ALPHA or DIGIT, but found '#'"},
        {" foo/sub", "Type must begin with ALPHA or DIGIT, but found ' '"},
        {"@foo/sub", "Type must begin with ALPHA or DIGIT, but found '@'"},
        {"a@/sub", "Type may only contain ALPHA, DIGIT, and the characters !#$&-^_.+, but found '@'"},
        {"a b/sub", "Type may only contain ALPHA, DIGIT, and the characters !#$&-^_.+, but found ' '"},
        {"a=/sub", "Type may only contain ALPHA, DIGIT, and the characters !#$&-^_.+, but found '='"},
        {"a;/sub", "Type may only contain ALPHA, DIGIT, and the characters !#$&-^_.+, but found ';'"},
        {"a\\/sub", "Type may only contain ALPHA, DIGIT, and the characters !#$&-^_.+, but found '\\'"},
        {"\u00e9/sub", "Type must begin with ALPHA or DIGIT, but found '\u00e9'"},
        {"a\u00e9/sub", "Type may only contain ALPHA, DIGIT, and the characters !#$&-^_.+, but found '\u00e9'"}
    };
  }

  @Test(dataProvider = "parseTypeInvalidProvider")
  public void parseTypeInvalid(String fullType, String message) {
    try {
      final ContentTypeParser parser;
      parser = new ContentTypeParser(fullType);

      parser.parseType();

      Assert.fail("It should have thrown");
    } catch (IllegalArgumentException expected) {
      assertEquals(expected.getMessage(), message);
    }
  }

  @DataProvider
  public Object[][] parseTypeValidProvider() {
    final List<Object[]> result;
    result = new ArrayList<>();

    result.add(new Object[] {"t/s", 1, "min valid"});
    result.add(new Object[] {"t/", 1, "empty subtype"});
    result.add(new Object[] {"application/json", 11, "regular"});
    result.add(new Object[] {"text/html; charset=utf-8", 4, "with parameters"});
    result.add(new Object[] {"text/html ", 4, "trailing space"});
    result.add(new Object[] {"a/b/c", 1, "stops at first slash"});
    result.add(new Object[] {"a/b@", 1, "does not validate subtype"});

    int idx;
    idx = 0;

    while (idx < VALID_FIRST.length()) {
      final char c;
      c = VALID_FIRST.charAt(idx);

      final String fullType;
      fullType = c + "/s";

      result.add(new Object[] {fullType, 1, "first char: " + c});

      idx++;
    }

    idx = 0;

    while (idx < VALID_REST.length()) {
      final char c;
      c = VALID_REST.charAt(idx);

      final String fullType;
      fullType = "a" + c + "/s";

      result.add(new Object[] {fullType, 2, "rest char: " + c});

      idx++;
    }

    final Object[][] array;
    array = result.toArray(new Object[0][]);

    return array;
  }

  @Test(dataProvider = "parseTypeValidProvider")
  public void parseTypeValid(String fullType, int expected, String description) {
    final ContentTypeParser parser;
    parser = new ContentTypeParser(fullType);

    final int slash;
    slash = parser.parseType();

    assertEquals(slash, expected);

    final int cursor;
    cursor = parser.index;

    assertEquals(cursor, expected + 1);
  }

  @DataProvider
  public Object[][] parseSubtypeInvalidProvider() {
    return new Object[][] {
        {"", "Subtype must not be empty"},
        {"; charset=utf-8", "Subtype must not be empty"},
        {" ; charset=utf-8", "Subtype must begin with ALPHA or DIGIT, but found ' '"},
        {"@", "Subtype must begin with ALPHA or DIGIT, but found '@'"},
        {"!", "Subtype must begin with ALPHA or DIGIT, but found '!'"},
        {"#", "Subtype must begin with ALPHA or DIGIT, but found '#'"},
        {".", "Subtype must begin with ALPHA or DIGIT, but found '.'"},
        {"+", "Subtype must begin with ALPHA or DIGIT, but found '+'"},
        {" html", "Subtype must begin with ALPHA or DIGIT, but found ' '"},
        {"html@", "Subtype may only contain ALPHA, DIGIT, and the characters !#$&-^_.+, but found '@'"},
        {"html/", "Subtype may only contain ALPHA, DIGIT, and the characters !#$&-^_.+, but found '/'"},
        {"html<", "Subtype may only contain ALPHA, DIGIT, and the characters !#$&-^_.+, but found '<'"},
        {"html,", "Subtype may only contain ALPHA, DIGIT, and the characters !#$&-^_.+, but found ','"},
        {"html=", "Subtype may only contain ALPHA, DIGIT, and the characters !#$&-^_.+, but found '='"},
        {"html:", "Subtype may only contain ALPHA, DIGIT, and the characters !#$&-^_.+, but found ':'"},
        {"html\\", "Subtype may only contain ALPHA, DIGIT, and the characters !#$&-^_.+, but found '\\'"},
        {"html\u00e9", "Subtype may only contain ALPHA, DIGIT, and the characters !#$&-^_.+, but found '\u00e9'"},
        {"\u00e9", "Subtype must begin with ALPHA or DIGIT, but found '\u00e9'"}
    };
  }

  @Test(dataProvider = "parseSubtypeInvalidProvider")
  public void parseSubtypeInvalid(String subtype, String message) {
    try {
      final ContentTypeParser parser;
      parser = atSubtype(subtype);

      parser.parseSubtype();

      Assert.fail("It should have thrown");
    } catch (IllegalArgumentException expected) {
      assertEquals(expected.getMessage(), message);
    }
  }

  @DataProvider
  public Object[][] parseSubtypeValidProvider() {
    final List<Object[]> result;
    result = new ArrayList<>();

    result.add(new Object[] {"html", 6, "regular"});
    result.add(new Object[] {"octet-stream", 14, "regular"});
    result.add(new Object[] {"svg+xml", 9, "structured suffix"});
    result.add(new Object[] {"vnd.api+json", 14, "faceted"});
    result.add(new Object[] {"html; charset=utf-8", 6, "stops at semicolon"});
    result.add(new Object[] {"html ; charset=utf-8", 6, "stops at space"});
    result.add(new Object[] {"html; charset=does-not-exist", 6, "does not validate parameters"});
    result.add(new Object[] {"html ; &", 6, "does not validate parameters"});

    int idx;
    idx = 0;

    while (idx < VALID_FIRST.length()) {
      final char c;
      c = VALID_FIRST.charAt(idx);

      final String subtype;
      subtype = String.valueOf(c);

      result.add(new Object[] {subtype, 3, "first char: " + c});

      idx++;
    }

    idx = 0;

    while (idx < VALID_REST.length()) {
      final char c;
      c = VALID_REST.charAt(idx);

      final String subtype;
      subtype = "a" + c;

      result.add(new Object[] {subtype, 4, "rest char: " + c});

      idx++;
    }

    final Object[][] array;
    array = result.toArray(new Object[0][]);

    return array;
  }

  @Test(dataProvider = "parseSubtypeValidProvider")
  public void parseSubtypeValid(String subtype, int expected, String description) {
    final ContentTypeParser parser;
    parser = atSubtype(subtype);

    parser.parseSubtype();

    final int cursor;
    cursor = parser.index;

    assertEquals(cursor, expected);
  }

  @DataProvider
  public Object[][] validProvider() {
    return new Object[][] {
        {"t/s", "min valid"},
        {"application/octet-stream", "regular"},
        {"text/html; charset=utf-8", "with parameters"},
        {"text/html  ;  charset=utf-8", "with parameters"},
        {"text/html;p=v", "with parameters"}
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
        {"", "Full type must not be empty"},
        {"text_html", "Full type must contain the '/' character"},
        {"/html", "Type must not be empty"},
        {"text/", "Subtype must not be empty"},
        {"text/html/html", "Subtype contains the invalid '/' character"},
        {"text/html<", "Subtype contains the invalid '<' character"},
        {" ", "Type must begin with ALPHA or DIGIT, but found ' '"},
        {"image/png; charset=utf-8", "Parameters are only allowed on text types"},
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
        {"application/json", StandardCharsets.US_ASCII}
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

  private ContentTypeParser atSubtype(String subtype) {
    final String fullType;
    fullType = "t/" + subtype;

    final ContentTypeParser parser;
    parser = new ContentTypeParser(fullType);

    parser.parseType();

    return parser;
  }

}

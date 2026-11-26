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
package objectox.http.media;

import static org.testng.Assert.assertEquals;

import java.util.ArrayList;
import java.util.List;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class ContentTypeTypeParserTest {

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
      final ContentTypeScanner scanner;
      scanner = new ContentTypeScanner(fullType);

      final ContentTypeTypeParser parser;
      parser = new ContentTypeTypeParser(scanner);

      parser.parse();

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
    final ContentTypeScanner scanner;
    scanner = new ContentTypeScanner(fullType);

    final ContentTypeTypeParser parser;
    parser = new ContentTypeTypeParser(scanner);

    final int slash;
    slash = parser.parse();

    assertEquals(slash, expected);

    final int cursor;
    cursor = scanner.index;

    assertEquals(cursor, expected + 1);
  }

}

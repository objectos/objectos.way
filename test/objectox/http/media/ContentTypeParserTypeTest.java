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

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class ContentTypeParserTypeTest {

  @DataProvider
  public Object[][] testCase01Provider() {
    return new Object[][] {
        {"", "Type must not be empty"}
    };
  }

  @Test(dataProvider = "testCase01Provider")
  public void testCase01(String fullType, String message) {
    parseInvalid(fullType, message);
  }

  @DataProvider
  public Object[][] testCase02Provider() {
    return new Object[][] {
        {"!foo/sub", "Type must begin with ALPHA or DIGIT, but found '!'"},
        {"#foo/sub", "Type must begin with ALPHA or DIGIT, but found '#'"},
        {"$foo/sub", "Type must begin with ALPHA or DIGIT, but found '$'"},
        {"&foo/sub", "Type must begin with ALPHA or DIGIT, but found '&'"},
        {"-foo/sub", "Type must begin with ALPHA or DIGIT, but found '-'"},
        {"^foo/sub", "Type must begin with ALPHA or DIGIT, but found '^'"},
        {"_foo/sub", "Type must begin with ALPHA or DIGIT, but found '_'"},
        {".foo/sub", "Type must begin with ALPHA or DIGIT, but found '.'"},
        {"+foo/sub", "Type must begin with ALPHA or DIGIT, but found '+'"},
        {" foo/sub", "Type must begin with ALPHA or DIGIT, but found ' '"},
        {";foo/sub", "Type must begin with ALPHA or DIGIT, but found ';'"},
        {"=foo/sub", "Type must begin with ALPHA or DIGIT, but found '='"},
        {"@foo/sub", "Type must begin with ALPHA or DIGIT, but found '@'"},
        {"<foo/sub", "Type must begin with ALPHA or DIGIT, but found '<'"},
        {"\\foo/sub", "Type must begin with ALPHA or DIGIT, but found '\\'"},
        {"%foo/sub", "Type must begin with ALPHA or DIGIT, but found '%'"},
        {"\tfoo/sub", "Type must begin with ALPHA or DIGIT, but found '\t'"},
        {"\rfoo/sub", "Type must begin with ALPHA or DIGIT, but found '\r'"},
        {"\nfoo/sub", "Type must begin with ALPHA or DIGIT, but found '\n'"},
        {"\u0080foo/sub", "Type must begin with ALPHA or DIGIT, but found '\u0080'"},
        {"\u00e9foo/sub", "Type must begin with ALPHA or DIGIT, but found '\u00e9'"}
    };
  }

  @Test(dataProvider = "testCase02Provider")
  public void testCase02(String fullType, String message) {
    parseInvalid(fullType, message);
  }

  @DataProvider
  public Object[][] testCase03Provider() {
    return new Object[][] {
        {"a /sub", "Type may only contain ALPHA, DIGIT, and the characters !#$&-^_.+, but found ' '"},
        {"a;/sub", "Type may only contain ALPHA, DIGIT, and the characters !#$&-^_.+, but found ';'"},
        {"a=/sub", "Type may only contain ALPHA, DIGIT, and the characters !#$&-^_.+, but found '='"},
        {"a@/sub", "Type may only contain ALPHA, DIGIT, and the characters !#$&-^_.+, but found '@'"},
        {"a</sub", "Type may only contain ALPHA, DIGIT, and the characters !#$&-^_.+, but found '<'"},
        {"a\\/sub", "Type may only contain ALPHA, DIGIT, and the characters !#$&-^_.+, but found '\\'"},
        {"a%/sub", "Type may only contain ALPHA, DIGIT, and the characters !#$&-^_.+, but found '%'"},
        {"a\t/sub", "Type may only contain ALPHA, DIGIT, and the characters !#$&-^_.+, but found '\t'"},
        {"a\r/sub", "Type may only contain ALPHA, DIGIT, and the characters !#$&-^_.+, but found '\r'"},
        {"a\n/sub", "Type may only contain ALPHA, DIGIT, and the characters !#$&-^_.+, but found '\n'"},
        {"a\u0080/sub", "Type may only contain ALPHA, DIGIT, and the characters !#$&-^_.+, but found '\u0080'"},
        {"a\u00e9/sub", "Type may only contain ALPHA, DIGIT, and the characters !#$&-^_.+, but found '\u00e9'"},
        {"application@/sub", "Type may only contain ALPHA, DIGIT, and the characters !#$&-^_.+, but found '@'"}
    };
  }

  @Test(dataProvider = "testCase03Provider")
  public void testCase03(String fullType, String message) {
    parseInvalid(fullType, message);
  }

  @DataProvider
  public Object[][] testCase04Provider() {
    return new Object[][] {
        {"/sub", "Type must not be empty"},
        {"/", "Type must not be empty"},
        {"/text", "Type must not be empty"}
    };
  }

  @Test(dataProvider = "testCase04Provider")
  public void testCase04(String fullType, String message) {
    parseInvalid(fullType, message);
  }

  @DataProvider
  public Object[][] testCase05Provider() {
    return new Object[][] {
        {"text", "Type must define a subtype"},
        {"text_html", "Type must define a subtype"},
        {"a", "Type must define a subtype"},
        {"application", "Type must define a subtype"},
        {"abc123", "Type must define a subtype"},
        {"a!#$&-^_.+", "Type must define a subtype"}
    };
  }

  @Test(dataProvider = "testCase05Provider")
  public void testCase05(String fullType, String message) {
    parseInvalid(fullType, message);
  }

  @DataProvider
  public Object[][] testCase06Provider() {
    return new Object[][] {
        {"t/", 1, "min valid"},
        {"application/", 11, "regular"},
        {"text/; charset=utf-8", 4, "with parameters"},
        {"a/b", 1, "stops at first slash"},
        {"a/@", 1, "does not validate subtype"}
    };
  }

  @Test(dataProvider = "testCase06Provider")
  public void testCase06(String fullType, int expected, String description) {
    final ContentTypeScanner scanner;
    scanner = new ContentTypeScanner(fullType);

    final ContentTypeParserType parser;
    parser = new ContentTypeParserType(scanner);

    final int slash;
    slash = parser.parse();

    assertEquals(slash, expected);

    final int cursor;
    cursor = scanner.index;

    assertEquals(cursor, expected + 1);
  }

  private void parseInvalid(String fullType, String message) {
    try {
      final ContentTypeScanner scanner;
      scanner = new ContentTypeScanner(fullType);

      final ContentTypeParserType parser;
      parser = new ContentTypeParserType(scanner);

      parser.parse();

      Assert.fail("It should have thrown");
    } catch (IllegalArgumentException expected) {
      assertEquals(expected.getMessage(), message);
    }
  }

}

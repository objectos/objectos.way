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

public class ContentTypeParserSubtypeTest {

  @DataProvider
  public Object[][] testCase01Provider() {
    return new Object[][] {
        {"", "Subtype must not be empty"}
    };
  }

  @Test(dataProvider = "testCase01Provider")
  public void testCase01(String text, String message) {
    parseInvalid(text, message);
  }

  @DataProvider
  public Object[][] testCase02Provider() {
    return new Object[][] {
        {"!foo", "Subtype must begin with ALPHA or DIGIT, but found '!'"},
        {"#foo", "Subtype must begin with ALPHA or DIGIT, but found '#'"},
        {"$foo", "Subtype must begin with ALPHA or DIGIT, but found '$'"},
        {"&foo", "Subtype must begin with ALPHA or DIGIT, but found '&'"},
        {"-foo", "Subtype must begin with ALPHA or DIGIT, but found '-'"},
        {"^foo", "Subtype must begin with ALPHA or DIGIT, but found '^'"},
        {"_foo", "Subtype must begin with ALPHA or DIGIT, but found '_'"},
        {".foo", "Subtype must begin with ALPHA or DIGIT, but found '.'"},
        {"+foo", "Subtype must begin with ALPHA or DIGIT, but found '+'"},
        {" foo", "Subtype must begin with ALPHA or DIGIT, but found ' '"},
        {"=foo", "Subtype must begin with ALPHA or DIGIT, but found '='"},
        {"/foo", "Subtype must begin with ALPHA or DIGIT, but found '/'"},
        {"@foo", "Subtype must begin with ALPHA or DIGIT, but found '@'"},
        {"<foo", "Subtype must begin with ALPHA or DIGIT, but found '<'"},
        {"\\foo", "Subtype must begin with ALPHA or DIGIT, but found '\\'"},
        {"%foo", "Subtype must begin with ALPHA or DIGIT, but found '%'"},
        {"\tfoo", "Subtype must begin with ALPHA or DIGIT, but found '\t'"},
        {"\rfoo", "Subtype must begin with ALPHA or DIGIT, but found '\r'"},
        {"\nfoo", "Subtype must begin with ALPHA or DIGIT, but found '\n'"},
        {"\u0080foo", "Subtype must begin with ALPHA or DIGIT, but found '\u0080'"},
        {"\u00e9foo", "Subtype must begin with ALPHA or DIGIT, but found '\u00e9'"}
    };
  }

  @Test(dataProvider = "testCase02Provider")
  public void testCase02(String text, String message) {
    parseInvalid(text, message);
  }

  @DataProvider
  public Object[][] testCase03Provider() {
    return new Object[][] {
        {"html/", "Subtype may only contain ALPHA, DIGIT, and the characters !#$&-^_.+, but found '/'"},
        {"html=", "Subtype may only contain ALPHA, DIGIT, and the characters !#$&-^_.+, but found '='"},
        {"html@", "Subtype may only contain ALPHA, DIGIT, and the characters !#$&-^_.+, but found '@'"},
        {"html<", "Subtype may only contain ALPHA, DIGIT, and the characters !#$&-^_.+, but found '<'"},
        {"html\\", "Subtype may only contain ALPHA, DIGIT, and the characters !#$&-^_.+, but found '\\'"},
        {"html%", "Subtype may only contain ALPHA, DIGIT, and the characters !#$&-^_.+, but found '%'"},
        {"html\t", "Subtype may only contain ALPHA, DIGIT, and the characters !#$&-^_.+, but found '\t'"},
        {"html\r", "Subtype may only contain ALPHA, DIGIT, and the characters !#$&-^_.+, but found '\r'"},
        {"html\n", "Subtype may only contain ALPHA, DIGIT, and the characters !#$&-^_.+, but found '\n'"},
        {"html\u0080", "Subtype may only contain ALPHA, DIGIT, and the characters !#$&-^_.+, but found '\u0080'"},
        {"html\u00e9", "Subtype may only contain ALPHA, DIGIT, and the characters !#$&-^_.+, but found '\u00e9'"}
    };
  }

  @Test(dataProvider = "testCase03Provider")
  public void testCase03(String text, String message) {
    parseInvalid(text, message);
  }

  @DataProvider
  public Object[][] testCase04Provider() {
    return new Object[][] {
        {";", "Subtype must not be empty"},
        {"; charset=utf-8", "Subtype must not be empty"},
        {";x", "Subtype must not be empty"}
    };
  }

  @Test(dataProvider = "testCase04Provider")
  public void testCase04(String text, String message) {
    parseInvalid(text, message);
  }

  @DataProvider
  public Object[][] testCase05Provider() {
    return new Object[][] {
        {"html", 4},
        {"octet-stream", 12},
        {"svg+xml", 7},
        {"vnd.api+json", 12},
        {"a!#$&-^_.+", 10}
    };
  }

  @Test(dataProvider = "testCase05Provider")
  public void testCase05(String text, int expected) {
    final ContentTypeScanner scanner;
    scanner = new ContentTypeScanner(text);

    final ContentTypeParserSubtype parser;
    parser = new ContentTypeParserSubtype(scanner);

    final int index;
    index = parser.parse();

    assertEquals(index, expected);

    assertEquals(scanner.index, expected);

    assertEquals(scanner.hasNext(), false);
  }

  @DataProvider
  public Object[][] testCase06Provider() {
    return new Object[][] {
        {"html;", 4},
        {"html; charset=utf-8", 4},
        {"a;b", 1}
    };
  }

  @Test(dataProvider = "testCase06Provider")
  public void testCase06(String text, int expected) {
    final ContentTypeScanner scanner;
    scanner = new ContentTypeScanner(text);

    final ContentTypeParserSubtype parser;
    parser = new ContentTypeParserSubtype(scanner);

    final int index;
    index = parser.parse();

    assertEquals(index, expected);

    assertEquals(scanner.index, expected);

    assertEquals(scanner.hasNext(), true);

    assertEquals(scanner.c, ';');

    assertEquals(scanner.next(), ContentTypeScanner.TSEMI);

    assertEquals(scanner.index, expected + 1);
  }

  @DataProvider
  public Object[][] testCase07Provider() {
    return new Object[][] {
        {"html ", 4},
        {"html ;", 4}
    };
  }

  @Test(dataProvider = "testCase07Provider")
  public void testCase07(String text, int expected) {
    final ContentTypeScanner scanner;
    scanner = new ContentTypeScanner(text);

    final ContentTypeParserSubtype parser;
    parser = new ContentTypeParserSubtype(scanner);

    final int index;
    index = parser.parse();

    assertEquals(index, expected);

    assertEquals(scanner.index, expected);

    assertEquals(scanner.hasNext(), true);

    assertEquals(scanner.c, ' ');

    assertEquals(scanner.next(), ContentTypeScanner.TSPACE);

    assertEquals(scanner.index, expected + 1);
  }

  private void parseInvalid(String text, String message) {
    try {
      final ContentTypeScanner scanner;
      scanner = new ContentTypeScanner(text);

      final ContentTypeParserSubtype parser;
      parser = new ContentTypeParserSubtype(scanner);

      parser.parse();

      Assert.fail("It should have thrown");
    } catch (IllegalArgumentException expected) {
      assertEquals(expected.getMessage(), message);
    }
  }

}

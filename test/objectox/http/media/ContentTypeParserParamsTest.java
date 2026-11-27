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

import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class ContentTypeParserParamsTest {

  @DataProvider
  public Object[][] testCase01Provider() {
    return new Object[][] {
        {""}
    };
  }

  @Test(dataProvider = "testCase01Provider")
  public void testCase01(String text) {
    final ContentTypeParams params;
    params = parse(text);

    assertEquals(params.charset(), null);
  }

  @DataProvider
  public Object[][] testCase02Provider() {
    return new Object[][] {
        {"; p=v"},
        {" ; p=v"},
        {"; p=v; q=w"},
        {"; p="}
    };
  }

  @Test(dataProvider = "testCase02Provider")
  public void testCase02(String text) {
    final ContentTypeParams params;
    params = parse(text);

    assertEquals(params.charset(), null);
  }

  @DataProvider
  public Object[][] testCase03Provider() {
    return new Object[][] {
        {"; charset=utf-8", StandardCharsets.UTF_8},
        {" ; charset=utf-8", StandardCharsets.UTF_8},
        {"; CHARSET=UTF-8", StandardCharsets.UTF_8},
        {"; p=v; charset=utf-8", StandardCharsets.UTF_8},
        {"; charset=iso-8859-1", StandardCharsets.ISO_8859_1}
    };
  }

  @Test(dataProvider = "testCase03Provider")
  public void testCase03(String text, Charset expected) {
    final ContentTypeParams params;
    params = parse(text);

    assertEquals(params.charset(), expected);
  }

  @DataProvider
  public Object[][] testCase04Provider() {
    return new Object[][] {
        {" ", "Trailing whitespace is not allowed"},
        {"; p=v ", "Trailing whitespace is not allowed"}
    };
  }

  @Test(dataProvider = "testCase04Provider")
  public void testCase04(String text, String message) {
    parseInvalid(text, message);
  }

  @DataProvider
  public Object[][] testCase05Provider() {
    return new Object[][] {
        {" &", "Expected the ';' character but found '&' instead"},
        {"; p=v &", "Expected the ';' character but found '&' instead"}
    };
  }

  @Test(dataProvider = "testCase05Provider")
  public void testCase05(String text, String message) {
    parseInvalid(text, message);
  }

  @DataProvider
  public Object[][] testCase06Provider() {
    return new Object[][] {
        {";", "Empty parameter declaration"},
        {"; ", "Empty parameter declaration"},
        {"; p=v;", "Empty parameter declaration"}
    };
  }

  @Test(dataProvider = "testCase06Provider")
  public void testCase06(String text, String message) {
    parseInvalid(text, message);
  }

  @DataProvider
  public Object[][] testCase07Provider() {
    return new Object[][] {
        {"; @", "Parameter name must begin with ALPHA or DIGIT, but found '@'"},
        {"; =", "Parameter name must begin with ALPHA or DIGIT, but found '='"},
        {"; p=v; @", "Parameter name must begin with ALPHA or DIGIT, but found '@'"}
    };
  }

  @Test(dataProvider = "testCase07Provider")
  public void testCase07(String text, String message) {
    parseInvalid(text, message);
  }

  @DataProvider
  public Object[][] testCase08Provider() {
    return new Object[][] {
        {"; p@", "Parameter name contains the invalid '@' character"},
        {"; p/", "Parameter name contains the invalid '/' character"}
    };
  }

  @Test(dataProvider = "testCase08Provider")
  public void testCase08(String text, String message) {
    parseInvalid(text, message);
  }

  @DataProvider
  public Object[][] testCase09Provider() {
    return new Object[][] {
        {"; p", "Missing parameter value declaration"},
        {"; p=q; r", "Missing parameter value declaration"}
    };
  }

  @Test(dataProvider = "testCase09Provider")
  public void testCase09(String text, String message) {
    parseInvalid(text, message);
  }

  @DataProvider
  public Object[][] testCase10Provider() {
    return new Object[][] {
        {"; p=@", "Parameter value contains the invalid '@' character"},
        {"; p=/", "Parameter value contains the invalid '/' character"}
    };
  }

  @Test(dataProvider = "testCase10Provider")
  public void testCase10(String text, String message) {
    parseInvalid(text, message);
  }

  @DataProvider
  public Object[][] testCase11Provider() {
    return new Object[][] {
        {"; charset=utf-8; charset=iso-8859-1", "Multiple charset parameters are not allowed"}
    };
  }

  @Test(dataProvider = "testCase11Provider")
  public void testCase11(String text, String message) {
    parseInvalid(text, message);
  }

  @DataProvider
  public Object[][] testCase12Provider() {
    return new Object[][] {
        {"; charset=does-not-exist", "Invalid charset parameter value: does-not-exist"},
        {"; charset=", "Invalid charset parameter value: "}
    };
  }

  @Test(dataProvider = "testCase12Provider")
  public void testCase12(String text, String message) {
    parseInvalid(text, message);
  }

  private ContentTypeParams parse(String text) {
    final ContentTypeScanner scanner;
    scanner = new ContentTypeScanner(text);

    final ContentTypeParserParams parser;
    parser = new ContentTypeParserParams(scanner);

    return parser.parse();
  }

  private void parseInvalid(String text, String message) {
    try {
      parse(text);

      Assert.fail("It should have thrown");
    } catch (IllegalArgumentException expected) {
      assertEquals(expected.getMessage(), message);
    }
  }

}

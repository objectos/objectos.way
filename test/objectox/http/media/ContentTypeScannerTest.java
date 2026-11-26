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

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class ContentTypeScannerTest {

  @DataProvider
  public Object[][] testCase01Provider() {
    return new Object[][] {
        {"", ""},
        {"013", "FFF"},
        {"abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ", "FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFF"},
        {"0123456789", "FFFFFFFFFF"},
        {"!#$&-^_.+", "CCCCCCCCC"},
        {"=ab/01", "EFFSFF"},
        {"/", "S"},
        {" ", "W"},
        {";", "M"},
        {"=", "E"},
        {"@", "I"},
        {"<", "I"},
        {"\\", "I"},
        {"\t", "I"},
        {"\r", "I"},
        {"\n", "I"},
        {"\u0080", "I"},
        {"\u00e9", "I"},
        {"text/html", "FFFFSFFFF"},
        {"text/html; charset=utf-8", "FFFFSFFFFMWFFFFFFFEFFFCF"}
    };
  }

  @Test(dataProvider = "testCase01Provider")
  public void testCase01(String text, String expected) {
    final ContentTypeScanner scanner;
    scanner = new ContentTypeScanner(text);

    int index;
    index = 0;

    while (index < text.length()) {
      assertEquals(scanner.hasNext(), true);

      final byte token;
      token = scanner.next();

      final char actual;
      actual = tokenLetter(token);

      assertEquals(actual, expected.charAt(index));

      assertEquals(scanner.c, text.charAt(index));

      assertEquals(scanner.index, index + 1);

      index++;
    }

    assertEquals(scanner.hasNext(), false);
  }

  private char tokenLetter(byte token) {
    return switch (token) {
      case ContentTypeScanner.TINVALID -> 'I';

      case ContentTypeScanner.TFIRST -> 'F';

      case ContentTypeScanner.TCHARS -> 'C';

      case ContentTypeScanner.TSLASH -> 'S';

      case ContentTypeScanner.TSPACE -> 'W';

      case ContentTypeScanner.TSEMI -> 'M';

      case ContentTypeScanner.TEQUALS -> 'E';

      default -> throw new AssertionError("Unexpected token: " + token);
    };
  }

}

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

import objectos.internal.Ascii;

final class ContentTypeScanner {

  static final byte[] TABLE;

  static final String TOKEN_CHARS = "!#$&-^_.+";

  static final byte TINVALID = 0;

  static final byte TFIRST = 1;

  static final byte TCHARS = 2;

  static final byte TSLASH = 3;

  static final byte TSPACE = 4;

  static final byte TSEMI = 5;

  static final byte TEQUALS = 6;

  static {
    final byte[] table;
    table = new byte[128];

    Ascii.fill(table, Ascii.alphaLower(), TFIRST);
    Ascii.fill(table, Ascii.alphaUpper(), TFIRST);
    Ascii.fill(table, Ascii.digit(), TFIRST);

    Ascii.fill(table, TOKEN_CHARS, TCHARS);

    table['/'] = TSLASH;
    table[' '] = TSPACE;
    table[';'] = TSEMI;
    table['='] = TEQUALS;

    TABLE = table;
  }

  char c;

  int index;

  private final String text;

  ContentTypeScanner(String text) {
    this.text = text;
  }

  final void advance() {
    index++;
  }

  final boolean hasNext() {
    return index < text.length();
  }

  final byte next() {
    final byte token;
    token = peek();

    advance();

    return token;
  }

  final byte peek() {
    final char ch;
    ch = text.charAt(index);

    c = ch;

    if (ch >= 128) {
      return TINVALID;
    }

    return TABLE[ch];
  }

  final String substring(int start, int end) {
    return text.substring(start, end);
  }

}

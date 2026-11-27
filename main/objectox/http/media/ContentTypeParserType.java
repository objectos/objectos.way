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

final class ContentTypeParserType {

  private final ContentTypeScanner scanner;

  ContentTypeParserType(ContentTypeScanner scanner) {
    this.scanner = scanner;
  }

  public final int parse() {
    if (scanner.hasNext()) {
      return parse0();
    } else {
      final String msg;
      msg = "Type must not be empty";

      throw new IllegalArgumentException(msg);
    }
  }

  private IllegalArgumentException illegalToken(String format) {
    final char c;
    c = scanner.c;

    final String msg;
    msg = format.formatted(c);

    return new IllegalArgumentException(msg);
  }

  private int parse0() {
    final byte first;
    first = scanner.next();

    return switch (first) {
      case ContentTypeScanner.TFIRST -> parse1();

      case ContentTypeScanner.TSLASH -> {
        final String msg;
        msg = "Type must not be empty";

        throw new IllegalArgumentException(msg);
      }

      default -> throw illegalToken("Type must begin with ALPHA or DIGIT, but found '%c'");
    };
  }

  private int parse1() {
    while (scanner.hasNext()) {
      final byte token;
      token = scanner.next();

      if (token == ContentTypeScanner.TSLASH) {
        return scanner.index - 1;
      }

      if (token == ContentTypeScanner.TFIRST) {
        continue;
      }

      if (token == ContentTypeScanner.TCHARS) {
        continue;
      }

      final char c;
      c = scanner.c;

      final String msg;
      msg = "Type may only contain ALPHA, DIGIT, and the characters %s, but found '%c'".formatted(ContentTypeScanner.TOKEN_CHARS, c);

      throw new IllegalArgumentException(msg);
    }

    final String msg;
    msg = "Type must define a subtype";

    throw new IllegalArgumentException(msg);
  }

}

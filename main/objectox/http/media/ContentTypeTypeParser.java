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

final class ContentTypeTypeParser {

  private final ContentTypeScanner scanner;

  ContentTypeTypeParser(ContentTypeScanner scanner) {
    this.scanner = scanner;
  }

  final int parse() {
    if (!scanner.hasNext()) {
      throw illegal("Type must not be empty");
    }

    final byte first;
    first = scanner.next();

    switch (first) {
      case ContentTypeScanner.TFIRST -> {}

      case ContentTypeScanner.TSLASH -> throw illegal("Type must not be empty");

      default -> throw illegal("Type must begin with ALPHA or DIGIT, but found '%c'", scanner.c);
    }

    boolean slash = false;

    loop: while (scanner.hasNext()) {
      final byte token;
      token = scanner.next();

      switch (token) {
        case ContentTypeScanner.TFIRST, ContentTypeScanner.TCHARS -> {}

        case ContentTypeScanner.TSLASH -> {
          slash = true;

          break loop;
        }

        default -> throw illegal("Type may only contain ALPHA, DIGIT, and the characters %s, but found '%c'", ContentTypeScanner.TOKEN_CHARS, scanner.c);
      }
    }

    if (!slash) {
      throw illegal("Type must define a subtype");
    }

    final int result;
    result = scanner.index - 1;

    return result;
  }

  private IllegalArgumentException illegal(String msg) {
    return new IllegalArgumentException(msg);
  }

  private IllegalArgumentException illegal(String format, Object... args) {
    final String msg;
    msg = format.formatted(args);

    return new IllegalArgumentException(msg);
  }

}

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

import java.nio.charset.Charset;

final class ContentTypeParserParams {

  private enum State {

    START,

    SEMICOLON,

    NAME,

    EQUALS,

    VALUE;

  }

  private Charset charset;

  private int nameEnd;

  private int nameStart;

  private final ContentTypeScanner scanner;

  private State state = State.START;

  private int valueEnd;

  private int valueStart;

  ContentTypeParserParams(ContentTypeScanner scanner) {
    this.scanner = scanner;
  }

  public final ContentTypeParams parse() {
    if (scanner.hasNext()) {
      return parse0();
    } else {
      return new ContentTypeParamsCharset(charset);
    }
  }

  private IllegalArgumentException illegalToken(String format) {
    final char c;
    c = scanner.c;

    final String msg;
    msg = format.formatted(c);

    return new IllegalArgumentException(msg);
  }

  private ContentTypeParams parse0() {
    while (scanner.hasNext()) {
      final byte token;
      token = scanner.next();

      state = parse1(token);
    }

    return parse2();
  }

  private State parse1(byte token) {
    return switch (state) {
      case START -> parse1Case0Start(token);

      case SEMICOLON -> parse1Case1Semicolon(token);

      case NAME -> parse1Case2Name(token);

      case EQUALS -> parse1Case3Equals(token);

      case VALUE -> parse1Case4Value(token);
    };
  }

  private State parse1Case0Start(byte token) {
    return switch (token) {
      case ContentTypeScanner.TSPACE -> State.START;

      case ContentTypeScanner.TSEMI -> State.SEMICOLON;

      default -> throw illegalToken("Expected the ';' character but found '%c' instead");
    };
  }

  private State parse1Case1Semicolon(byte token) {
    return switch (token) {
      case ContentTypeScanner.TSPACE -> State.SEMICOLON;

      case ContentTypeScanner.TFIRST -> {
        nameStart = scanner.index - 1;

        yield State.NAME;
      }

      default -> throw illegalToken("Parameter name must begin with ALPHA or DIGIT, but found '%c'");
    };
  }

  private State parse1Case2Name(byte token) {
    return switch (token) {
      case ContentTypeScanner.TFIRST,
           ContentTypeScanner.TCHARS -> State.NAME;

      case ContentTypeScanner.TEQUALS -> {
        nameEnd = scanner.index - 1;

        valueStart = scanner.index;

        yield State.EQUALS;
      }

      default -> throw illegalToken("Parameter name contains the invalid '%c' character");
    };
  }

  private State parse1Case3Equals(byte token) {
    return switch (token) {
      case ContentTypeScanner.TFIRST,
           ContentTypeScanner.TCHARS -> State.VALUE;

      case ContentTypeScanner.TSEMI -> {
        valueEnd = scanner.index - 1;

        parse3Charset();

        yield State.SEMICOLON;
      }

      default -> throw illegalToken("Parameter value contains the invalid '%c' character");
    };
  }

  private State parse1Case4Value(byte token) {
    return switch (token) {
      case ContentTypeScanner.TFIRST,
           ContentTypeScanner.TCHARS -> State.VALUE;

      case ContentTypeScanner.TSPACE -> {
        valueEnd = scanner.index - 1;

        parse3Charset();

        yield State.START;
      }

      case ContentTypeScanner.TSEMI -> {
        valueEnd = scanner.index - 1;

        parse3Charset();

        yield State.SEMICOLON;
      }

      default -> throw illegalToken("Parameter value contains the invalid '%c' character");
    };
  }

  private ContentTypeParams parse2() {
    switch (state) {
      case START -> {
        final String msg;
        msg = "Trailing whitespace is not allowed";

        throw new IllegalArgumentException(msg);
      }

      case SEMICOLON -> {
        final String msg;
        msg = "Empty parameter declaration";

        throw new IllegalArgumentException(msg);
      }

      case NAME -> {
        final String msg;
        msg = "Missing parameter value declaration";

        throw new IllegalArgumentException(msg);
      }

      case EQUALS,
           VALUE -> {
        valueEnd = scanner.index;

        parse3Charset();
      }
    }

    return new ContentTypeParamsCharset(charset);
  }

  private void parse3Charset() {
    final String name;
    name = scanner.substring(nameStart, nameEnd);

    if (!name.equalsIgnoreCase("charset")) {
      return;
    }

    if (charset != null) {
      final String msg;
      msg = "Multiple charset parameters are not allowed";

      throw new IllegalArgumentException(msg);
    }

    final String value;
    value = scanner.substring(valueStart, valueEnd);

    try {
      charset = Charset.forName(value);
    } catch (IllegalArgumentException e) {
      final String msg;
      msg = "Invalid charset parameter value: " + value;

      throw new IllegalArgumentException(msg, e);
    }
  }

}

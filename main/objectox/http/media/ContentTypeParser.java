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

import java.nio.charset.Charset;
import objectos.http.media.ContentType;
import objectos.internal.Ascii;

public final class ContentTypeParser {

  private static final byte[] TABLE;

  private static final String TOKEN_CHARS = "!#$&-^_.+";

  private static final byte TFIRST = 1;

  private static final byte TCHARS = 2;

  private static final byte TSLASH = 3;

  private static final byte TSPACE = 4;

  private static final byte TSEMI = 5;

  private static final byte TEQUALS = 6;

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

  private enum State {

    START,

    TYPE,

    SLASH,

    SUBTYPE,

    OWS1,

    SEMICOLON,

    OWS2,

    PNAME,

    PEQUALS,

    PVALUE;

  }

  int index;

  private char c;

  private final String fullType;

  public ContentTypeParser(String fullType) {
    this.fullType = fullType;
  }

  public final ContentType parse() {
    final int length;
    length = validateLength();

    final State state;
    state = validateMain(length);

    validateEnd(state);

    final Charset charset;
    charset = parseCharset();

    return new ContentTypePojo(fullType, charset);
  }

  final void parseSubtype() {
    if (!hasNext()) {
      throw illegal("Subtype must not be empty");
    }

    final byte first;
    first = next("Subtype");

    switch (first) {
      case TFIRST -> {}

      case TSEMI -> throw illegal("Subtype must not be empty");

      default -> throw illegal("Subtype must begin with ALPHA or DIGIT, but found '%c'", c);
    }

    loop: while (hasNext()) {
      final byte token;
      token = next("Subtype");

      switch (token) {
        case TFIRST, TCHARS -> {}

        case TSPACE, TSEMI -> {
          index--;

          break loop;
        }

        default -> throw illegal("Subtype may only contain ALPHA, DIGIT, and the characters %s, but found '%c'", TOKEN_CHARS, c);
      }
    }
  }

  final int parseType() {
    if (!hasNext()) {
      throw illegal("Type must not be empty");
    }

    final byte first;
    first = next();

    switch (first) {
      case TFIRST -> {}

      case TSLASH -> throw illegal("Type must not be empty");

      default -> throw illegal("Type must begin with ALPHA or DIGIT, but found '%c'", c);
    }

    boolean slash = false;

    loop: while (hasNext()) {
      final byte token;
      token = next();

      switch (token) {
        case TFIRST, TCHARS -> {}

        case TSLASH -> {
          slash = true;

          break loop;
        }

        default -> throw illegal("Type may only contain ALPHA, DIGIT, and the characters %s, but found '%c'", TOKEN_CHARS, c);
      }
    }

    if (!slash) {
      throw illegal("Type must define a subtype");
    }

    final int result;
    result = index - 1;

    return result;
  }

  private boolean hasNext() {
    return index < fullType.length();
  }

  private byte next() {
    return next("Type");
  }

  private byte next(String name) {
    final int idx;
    idx = index++;

    c = fullType.charAt(idx);

    return tokenAt(idx, name);
  }

  private Charset parseCharset() {
    Charset result;
    result = null;

    int index;
    index = fullType.indexOf(';');

    while (index >= 0) {
      final int next;
      next = fullType.indexOf(';', index + 1);

      final int end;
      end = next < 0 ? fullType.length() : next;

      final String parameter;
      parameter = fullType.substring(index + 1, end);

      final String trimmed;
      trimmed = parameter.trim();

      final int equals;
      equals = trimmed.indexOf('=');

      if (equals >= 0) {
        final String parameterName;
        parameterName = trimmed.substring(0, equals);

        if (parameterName.equalsIgnoreCase("charset")) {
          if (result != null) {
            final String msg;
            msg = "Multiple charset parameters are not allowed";

            throw new IllegalArgumentException(msg);
          }

          final String parameterValue;
          parameterValue = trimmed.substring(equals + 1);

          final String value;
          value = parameterValue.trim();

          result = parseCharsetValue(value);
        }
      }

      index = next;
    }

    return result;
  }

  private Charset parseCharsetValue(String value) {
    try {
      return Charset.forName(value);
    } catch (IllegalArgumentException e) {
      final String msg;
      msg = "Invalid charset parameter value: " + value;

      throw new IllegalArgumentException(msg, e);
    }
  }

  private byte tokenAt(int idx, String name) {
    final char c;
    c = fullType.charAt(idx);

    if (c >= 128) {
      final String msg;
      msg = "%s contains the invalid character: 0x%02x".formatted(name, (int) c);

      throw new IllegalArgumentException(msg);
    }

    return TABLE[c];
  }

  private int validateLength() {
    final int length;
    length = fullType.length();

    if (length == 0) {
      final String msg;
      msg = "Full type must not be empty";

      throw new IllegalArgumentException(msg);
    }

    return length;
  }

  private State validateMain(int length) {
    int index;
    index = 0;

    State state;
    state = State.START;

    while (index < length) {
      final int idx;
      idx = index++;

      final char c;
      c = fullType.charAt(idx);

      if (c >= 128) {
        final String msg;
        msg = "Full type contains the invalid character: 0x%02x".formatted((int) c);

        throw new IllegalArgumentException(msg);
      }

      final byte token;
      token = TABLE[c];

      state = switch (state) {
        case START -> consumeStart(c, token);

        case TYPE -> consumeType(c, token);

        case SLASH -> consumeSlash(c, token);

        case SUBTYPE -> consumeSubtype(c, token);

        case OWS1 -> consumeOws1(c, token);

        case SEMICOLON -> consumeSemicolon(c, token);

        case OWS2 -> consumeOws2(c, token);

        case PNAME -> consumePname(c, token);

        case PEQUALS -> consumePequals(c, token);

        case PVALUE -> consumePvalue(c, token);
      };
    }

    return state;
  }

  private void validateEnd(State state) {
    switch (state) {
      case SUBTYPE, PEQUALS, PVALUE -> {}

      case START, TYPE -> throw illegal("Full type must contain the '/' character");

      case SLASH -> throw illegal("Subtype must not be empty");

      case OWS1 -> throw illegal("Trailing whitespace is not allowed");

      case SEMICOLON, OWS2 -> throw illegal("Empty parameter declaration");

      case PNAME -> throw illegal("Missing parameter value declaration");
    }
  }

  private State consumeStart(char c, byte token) {
    return switch (token) {
      case TFIRST -> State.TYPE;

      case TSLASH -> throw illegal("Type must not be empty");

      default -> throw illegal("Type must begin with ALPHA or DIGIT, but found '%c'".formatted(c));
    };
  }

  private State consumeType(char c, byte token) {
    return switch (token) {
      case TFIRST, TCHARS -> State.TYPE;

      case TSLASH -> State.SLASH;

      default -> throw illegal("Type contains the invalid '%c' character".formatted(c));
    };
  }

  private State consumeSlash(char c, byte token) {
    return switch (token) {
      case TFIRST -> State.SUBTYPE;

      default -> throw illegal("Subtype must begin with ALPHA or DIGIT, but found '%c'".formatted(c));
    };
  }

  private State consumeSubtype(char c, byte token) {
    return switch (token) {
      case TFIRST, TCHARS -> State.SUBTYPE;

      case TSPACE -> State.OWS1;

      case TSEMI -> {
        checkText();

        yield State.SEMICOLON;
      }

      default -> throw illegal("Subtype contains the invalid '%c' character".formatted(c));
    };
  }

  private State consumeOws1(char c, byte token) {
    return switch (token) {
      case TSPACE -> State.OWS1;

      case TSEMI -> {
        checkText();

        yield State.SEMICOLON;
      }

      default -> throw illegal("Expected the ';' character but found '%c' instead".formatted(c));
    };
  }

  private State consumeSemicolon(char c, byte token) {
    return switch (token) {
      case TFIRST -> State.PNAME;

      case TSPACE -> State.OWS2;

      default -> throw illegal("Parameter name must begin with ALPHA or DIGIT, but found '%c'".formatted(c));
    };
  }

  private State consumeOws2(char c, byte token) {
    return switch (token) {
      case TFIRST -> State.PNAME;

      case TSPACE -> State.OWS2;

      default -> throw illegal("Parameter name must begin with ALPHA or DIGIT, but found '%c'".formatted(c));
    };
  }

  private State consumePname(char c, byte token) {
    return switch (token) {
      case TFIRST, TCHARS -> State.PNAME;

      case TEQUALS -> State.PEQUALS;

      default -> throw illegal("Parameter name contains the invalid '%c' character".formatted(c));
    };
  }

  private State consumePequals(char c, byte token) {
    return switch (token) {
      case TFIRST, TCHARS -> State.PVALUE;

      case TSPACE -> State.OWS1;

      case TSEMI -> State.SEMICOLON;

      default -> throw illegal("Parameter value contains the invalid '%c' character".formatted(c));
    };
  }

  private State consumePvalue(char c, byte token) {
    return switch (token) {
      case TFIRST, TCHARS -> State.PVALUE;

      case TSPACE -> State.OWS1;

      case TSEMI -> State.SEMICOLON;

      default -> throw illegal("Parameter value contains the invalid '%c' character".formatted(c));
    };
  }

  private void checkText() {
    if (!fullType.startsWith("text")) {
      final String msg;
      msg = "Parameters are only allowed on text types";

      throw new IllegalArgumentException(msg);
    }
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

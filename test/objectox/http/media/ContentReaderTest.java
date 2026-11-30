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
import static org.testng.Assert.assertThrows;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;
import java.nio.charset.StandardCharsets;
import objectos.http.media.ContentType;
import org.testng.annotations.Test;

public class ContentReaderTest {

  @Test
  public void binaryTo01() throws IOException {
    final ContentReader subject;
    subject = new ContentReader(
        ContentType.of("text/plain"),

        new StringReader("A\u00E9")
    );

    final ByteArrayOutputStream out;
    out = new ByteArrayOutputStream();

    subject.binaryTo(out);

    final byte[] res;
    res = out.toByteArray();

    final byte[] expected;
    expected = "A\u00E9".getBytes(StandardCharsets.UTF_8);

    assertEquals(res, expected);
  }

  @Test
  public void binaryTo02() throws IOException {
    final ContentType type;
    type = ContentType.of("text/plain; charset=ISO-8859-1");

    final ContentReader subject;
    subject = new ContentReader(type, new StringReader("\u00E9"));

    final ByteArrayOutputStream out;
    out = new ByteArrayOutputStream();

    subject.binaryTo(out);

    final byte[] res;
    res = out.toByteArray();

    final byte[] expected;
    expected = new byte[] {(byte) 0xE9};

    assertEquals(res, expected);
  }

  @Test
  public void binaryTo03() throws IOException {
    final TrackingReader reader;
    reader = new TrackingReader("foo");

    final ContentReader subject;
    subject = new ContentReader(ContentType.TEXT_PLAIN, reader);

    final ByteArrayOutputStream out;
    out = new ByteArrayOutputStream();

    subject.binaryTo(out);

    final byte[] res;
    res = out.toByteArray();

    final byte[] expected;
    expected = "foo".getBytes(StandardCharsets.UTF_8);

    assertEquals(res, expected);

    assertEquals(reader.closed, true);
  }

  @Test
  public void binaryTo04() {
    final FailingReader reader;
    reader = new FailingReader();

    final ContentReader subject;
    subject = new ContentReader(ContentType.TEXT_PLAIN, reader);

    final ByteArrayOutputStream out;
    out = new ByteArrayOutputStream();

    assertThrows(IOException.class, () -> subject.binaryTo(out));

    assertEquals(reader.closed, true);
  }

  @Test
  public void toTestableText01() {
    final ContentReader subject;
    subject = new ContentReader(ContentType.TEXT_PLAIN, new TrackingReader("foo"));

    assertEquals(subject.toTestableText(), """
    text/plain; charset=utf-8
    TrackingReader[foo]\
    """);
  }

  private static final class FailingReader extends Reader {

    private boolean closed;

    @Override
    public final void close() {
      closed = true;
    }

    @Override
    public final int read(char[] cbuf, int off, int len) throws IOException {
      throw new IOException("boom");
    }

  }

  private static final class TrackingReader extends Reader {

    private boolean closed;

    private int index;

    private final String value;

    private TrackingReader(String value) {
      this.value = value;
    }

    @Override
    public final void close() {
      closed = true;
    }

    @Override
    public final int read(char[] cbuf, int off, int len) {
      if (index >= value.length()) {
        return -1;
      }

      final int count;
      count = Math.min(len, value.length() - index);

      value.getChars(index, index + count, cbuf, off);

      index += count;

      return count;
    }

    @Override
    public final String toString() {
      return "TrackingReader[" + value + "]";
    }

  }

}

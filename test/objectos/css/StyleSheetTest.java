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
package objectos.css;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertThrows;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import objectos.notes.Note1;
import objectos.notes.util.NoOpNoteSink;
import org.testng.annotations.Test;

public class StyleSheetTest {

  @Test(description = "writeTo(OutputStream) writes UTF-8 CSS without closing the stream")
  public void writeToOutputStream01() throws IOException {
    final StyleSheet sheet;
    sheet = StyleSheet.create(opts -> {
      opts.systemBase("""
      /* caf\u00E9 */
      html {
        line-height: 1.5;
      }
      """);
    });

    final TrackingOutputStream out;
    out = new TrackingOutputStream();

    sheet.writeTo(out);

    final byte[] actual;
    actual = out.toByteArray();

    final String expectedCss;
    expectedCss = """
    @layer base {
      html {
        line-height: 1.5;
      }
    }
    """;

    final byte[] expected;
    expected = expectedCss.getBytes(StandardCharsets.UTF_8);

    assertEquals(actual, expected);

    assertEquals(out.closed, false);
  }

  @Test(description = "writeTo(OutputStream) encodes non-ASCII CSS output as UTF-8")
  public void writeToOutputStream02() throws IOException {
    final StyleSheet sheet;
    sheet = StyleSheet.create(opts -> {
      opts.systemBase("""
      .quote::before {
        content: "\u2014 caf\u00E9";
      }
      """);
    });

    final ByteArrayOutputStream out;
    out = new ByteArrayOutputStream();

    sheet.writeTo(out);

    final byte[] actual;
    actual = out.toByteArray();

    final String expectedCss;
    expectedCss = """
    @layer base {
      .quote::before {
        content: "\u2014 caf\u00E9";
      }
    }
    """;

    final byte[] expected;
    expected = expectedCss.getBytes(StandardCharsets.UTF_8);

    assertEquals(actual, expected);
  }

  @Test(description = "writeTo(OutputStream) rejects null stream")
  public void writeToOutputStream03() {
    final StyleSheet sheet;
    sheet = StyleSheet.create(opts -> {
      opts.systemBase("");
    });

    assertThrows(NullPointerException.class, () -> {
      sheet.writeTo((OutputStream) null);
    });
  }

  @Test(description = "writeTo(OutputStream) propagates IOException")
  public void writeToOutputStream04() {
    final StyleSheet sheet;
    sheet = StyleSheet.create(opts -> {
      opts.systemBase("""
      html {
        line-height: 1.5;
      }
      """);
    });

    final FailingOutputStream out;
    out = new FailingOutputStream();

    assertThrows(IOException.class, () -> {
      sheet.writeTo(out);
    });
  }

  @Test(description = "writeTo(OutputStream) generates CSS lazily on each call")
  public void writeToOutputStream05() throws IOException {
    final CountingNoteSink sink;
    sink = new CountingNoteSink();

    final StyleSheet sheet;
    sheet = StyleSheet.create(opts -> {
      opts.noteSink(sink);

      opts.systemBase("");

      opts.scanClass(int.class);
    });

    assertEquals(sink.count, 0);

    final ByteArrayOutputStream out1;
    out1 = new ByteArrayOutputStream();

    sheet.writeTo(out1);

    assertEquals(sink.count, 1);

    final ByteArrayOutputStream out2;
    out2 = new ByteArrayOutputStream();

    sheet.writeTo(out2);

    assertEquals(sink.count, 2);
  }

  private static final class CountingNoteSink extends NoOpNoteSink {

    private int count;

    @Override
    public final <T1> void send(Note1<T1> note, T1 value) {
      count++;
    }

  }

  private static final class FailingOutputStream extends OutputStream {

    @Override
    public final void write(int b) throws IOException {
      throw new IOException("boom");
    }

  }

  private static final class TrackingOutputStream extends ByteArrayOutputStream {

    private boolean closed;

    @Override
    public final void close() throws IOException {
      closed = true;

      super.close();
    }

  }

}

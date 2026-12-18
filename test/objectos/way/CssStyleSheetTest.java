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
package objectos.way;

import static org.testng.Assert.assertEquals;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import objectos.css.StyleSheet;
import objectos.http.Result;
import objectos.http.media.Content;
import objectos.http.media.ContentProvider;
import objectos.http.media.ContentType;
import objectos.lang.BinaryObject;
import objectos.lang.Testable;
import objectos.notes.Note1;
import objectos.notes.util.NoOpNoteSink;
import org.testng.annotations.Test;

public class CssStyleSheetTest {

  @Test(description = "StyleSheet is not a BinaryObject, HTTP result, nor a Testable")
  public void api() {
    final boolean binaryObject;
    binaryObject = BinaryObject.class.isAssignableFrom(StyleSheet.class);

    assertEquals(binaryObject, false);

    final boolean contentProvider;
    contentProvider = ContentProvider.class.isAssignableFrom(StyleSheet.class);

    assertEquals(contentProvider, false);

    final boolean result;
    result = Result.class.isAssignableFrom(StyleSheet.class);

    assertEquals(result, false);

    final boolean testable;
    testable = Testable.class.isAssignableFrom(StyleSheet.class);

    assertEquals(testable, false);
  }

  @Test(description = "StyleSheet::writeTo adapts lazily to Content")
  public void content() throws IOException {
    final CountingNoteSink sink;
    sink = new CountingNoteSink();

    final StyleSheet sheet;
    sheet = StyleSheet.create(opts -> {
      opts.noteSink(sink);

      opts.systemBase("""
      html {
        line-height: 1.5;
      }
      """);

      opts.scanClass(int.class);
    });

    final Content content;
    content = Content.of(ContentType.TEXT_CSS, sheet::writeTo);

    assertEquals(sink.count, 0);

    final ByteArrayOutputStream out;
    out = new ByteArrayOutputStream();

    content.binaryTo(out);

    assertEquals(sink.count, 1);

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
  }

  private static final class CountingNoteSink extends NoOpNoteSink {

    private int count;

    @Override
    public final <T1> void send(Note1<T1> note, T1 value) {
      count++;
    }

  }

}

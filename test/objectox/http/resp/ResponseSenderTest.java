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
package objectox.http.resp;

import static org.testng.Assert.assertEquals;

import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;
import java.nio.charset.StandardCharsets;
import objectos.http.Status;
import objectos.http.media.Content;
import objectos.http.media.ContentType;
import objectos.way.Y;
import objectos.y.OutputStreamY;
import org.testng.annotations.Test;

public class ResponseSenderTest {

  @Test
  public void send01() throws IOException {
    assertEquals(
        ResponseSenderY.send(
            opts -> {
              opts.bufferSize = 64;

              opts.outputStream = OutputStreamY.create();
            },

            opts -> {
              opts.status(Status.OK);
            }
        ),

        """
        HTTP/1.1 200 OK\r
        \r
        """
    );
  }

  @Test(description = "send(bytes)")
  public void send02() throws IOException {
    final byte[] bytes;
    bytes = "send(bytes)".getBytes(StandardCharsets.US_ASCII);

    assertEquals(
        ResponseSenderY.send(
            opts -> {
              opts.bufferSize = 64;

              opts.outputStream = OutputStreamY.create();
            },

            opts -> {
              opts.status(Status.OK);

              opts.send(bytes);
            }
        ),

        """
        HTTP/1.1 200 OK\r
        Content-Length: 11\r
        \r
        send(bytes)\
        """
    );
  }

  @Test(description = "send(Reader)")
  public void send03() throws IOException {
    assertEquals(
        ResponseSenderY.send(
            opts -> {
              opts.bufferSize = 64;

              opts.outputStream = OutputStreamY.create();
            },

            opts -> {
              opts.status(Status.OK);

              opts.send(Content.of(ContentType.TEXT_PLAIN, new StringReader("foo")));
            }
        ),

        """
        HTTP/1.1 200 OK\r
        Content-Type: text/plain; charset=utf-8\r
        Transfer-Encoding: chunked\r
        \r
        03\r
        foo\r
        0\r
        \r
        """
    );
  }

  @Test(description = "HEAD send(Reader)")
  public void send04() {
    final TrackingReader reader;
    reader = new TrackingReader("foo");

    final ResponsePojo subject;
    subject = ResponsePojo.create0(opts -> {
      opts.status(Status.OK);

      opts.send(Content.of(ContentType.TEXT_PLAIN, reader));
    });

    assertEquals(
        subject.toString(Y.clockFixed(), true),

        """
        HTTP/1.1 200 OK\r
        Content-Type: text/plain; charset=utf-8\r
        Transfer-Encoding: chunked\r
        \r
        """
    );

    assertEquals(reader.closed, true);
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

  }

}

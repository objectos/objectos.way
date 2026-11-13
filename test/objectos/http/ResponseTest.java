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
package objectos.http;

import static org.testng.Assert.assertEquals;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import java.util.List;
import objectos.http.media.Content;
import objectos.http.media.ContentProvider;
import objectos.http.media.ContentType;
import objectos.lang.BinaryObject;
import objectox.http.Header;
import objectox.http.resp.ResponseEntity;
import objectox.http.resp.ResponsePojo;
import objectox.http.resp.StatusEnum;
import org.testng.annotations.Test;

public class ResponseTest {

  @Test
  public void create01() {
    final Content content;
    content = Content.of(ContentType.TEXT_PLAIN, "test");

    assertEquals(
        Response.create(opts -> {
          opts.status(Status.BAD_REQUEST);

          opts.header(HeaderName.CONNECTION, "close");

          opts.send(content);
        }),

        new ResponsePojo(
            StatusEnum.BAD_REQUEST,

            List.of(new Header(HeaderName.CONNECTION, "close")),

            new ResponseEntity.OfContent(content),

            true
        )
    );
  }

  @Test
  public void of01() {
    final Content content;
    content = Content.of(ContentType.TEXT_PLAIN, "test");

    assertEquals(
        Response.of(Status.NOT_FOUND, content),

        new ResponsePojo(
            StatusEnum.NOT_FOUND,

            List.of(Header.DATE),

            new ResponseEntity.OfContent(content),

            false
        )
    );
  }

  @Test
  public void of02() {
    final Content content;
    content = Content.of(ContentType.TEXT_PLAIN, "test");

    final ContentProvider provider;
    provider = () -> content;

    assertEquals(
        Response.of(Status.NOT_FOUND, provider),

        new ResponsePojo(
            StatusEnum.NOT_FOUND,

            List.of(Header.DATE),

            new ResponseEntity.OfContent(content),

            false
        )
    );
  }

  @Test(description = "empty string if content is not testable")
  public void toTestableText01() {
    final Content content;
    content = Content.of(ContentType.TEXT_PLAIN, "test");

    final Response subject;
    subject = Response.create(opts -> {
      opts.send(content);
    });

    assertEquals(
        subject.toTestableText(),

        """
        200 OK
        %s\
        """.formatted(content.toTestableText())
    );
  }

  @Test(description = "testable text if content is testable")
  public void toTestableText02() {
    class TestableContent implements BinaryObject, ContentProvider {

      @Override
      public final void binaryTo(OutputStream out) throws IOException {
        final byte[] bytes;
        bytes = "# Heading 1".getBytes(StandardCharsets.UTF_8);

        out.write(bytes);
      }

      @Override
      public final Content toContent() {
        return Content.of(ContentType.TEXT_HTML, this);
      }

      @Override
      public final String toTestableText() {
        return "# Heading 1\n";
      }

    }

    final ContentProvider content;
    content = new TestableContent();

    final Response subject;
    subject = Response.create(opts -> {
      opts.send(content);
    });

    assertEquals(
        subject.toTestableText(),

        """
        200 OK
        text/html; charset=utf-8
        # Heading 1
        """
    );
  }

}

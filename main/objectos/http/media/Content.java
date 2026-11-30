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
package objectos.http.media;

import java.io.Reader;
import java.nio.charset.StandardCharsets;
import java.util.Objects;
import objectos.http.Result;
import objectos.http.RoutingOption;
import objectos.lang.BinaryObject;
import objectox.http.media.ContentBinaryObject;
import objectox.http.media.ContentBytes;
import objectox.http.media.ContentReader;

/// Represents content associated to a `ContentType` to be transmitted over the
/// HTTP protocol.
public sealed interface Content
    extends
    BinaryObject,
    Result,
    RoutingOption
    permits
    ContentBinaryObject,
    ContentBytes,
    ContentReader {

  /// Returns a new `Content` object whose contents are provided by the
  /// specified `BinaryObject`.
  ///
  /// @param contentType the type of the content
  /// @param contents the string providing the `UTF-8` bytes
  ///
  /// @return a newly created content object
  static Content of(ContentType contentType, BinaryObject contents) {
    return new ContentBinaryObject(
        Objects.requireNonNull(contentType, "contentType == null"),

        Objects.requireNonNull(contents, "contents == null")
    );
  }

  /// Returns a new `Content` object whose contents are the specified bytes.
  ///
  /// @param contentType the type of the content
  /// @param bytes the contents
  ///
  /// @return a newly created content object
  static Content of(ContentType contentType, byte[] bytes) {
    final ContentType type;
    type = Objects.requireNonNull(contentType, "contentType == null");

    final byte[] value;
    value = bytes.clone();

    return new ContentBytes(type, value);
  }

  /// Returns a new `Content` object whose contents are provided by the
  /// specified `Reader`, encoded using the charset of the content type or
  /// `UTF-8` if the content type does not declare one.
  ///
  /// The reader is consumed and closed when the content is sent.
  ///
  /// @param contentType the type of the content
  /// @param source the reader providing the characters
  ///
  /// @return a newly created content object
  static Content of(ContentType contentType, Reader source) {
    final ContentType type;
    type = Objects.requireNonNull(contentType, "contentType == null");

    final Reader reader;
    reader = Objects.requireNonNull(source, "source == null");

    return new ContentReader(type, reader);
  }

  /// Returns a new `Content` object whose contents are the `UTF-8` bytes of the
  /// specified string.
  ///
  /// @param contentType the type of the content
  /// @param contents the string providing the `UTF-8` bytes
  ///
  /// @return a newly created content object
  static Content of(ContentType contentType, String contents) {
    final ContentType type;
    type = Objects.requireNonNull(contentType, "contentType == null");

    final byte[] value;
    value = contents.getBytes(StandardCharsets.UTF_8);

    return new ContentBytes(type, value);
  }

}
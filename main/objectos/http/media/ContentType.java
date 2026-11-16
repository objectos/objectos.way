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

import java.nio.charset.Charset;
import objectox.http.media.ContentTypeParser;
import objectox.http.media.ContentTypePojo;

/// Represents the value of a `Content-Type` HTTP header such as
/// `text/html; charset=utf-8` and `application/json`.
public sealed interface ContentType permits ContentTypePojo {

  /// The `application/octet-stream` content type.
  ContentType APPLICATION_OCTET_STREAM = ContentType.of("application/octet-stream");

  /// The `application/xml` content type.
  ContentType APPLICATION_XML = ContentType.of("application/xml");

  /// The `image/avif` content type.
  ContentType IMAGE_AVIF = ContentType.of("image/avif");

  /// The `image/gif` content type.
  ContentType IMAGE_GIF = ContentType.of("image/gif");

  /// The `image/jpeg` content type.
  ContentType IMAGE_JPEG = ContentType.of("image/jpeg");

  /// The `image/png` content type.
  ContentType IMAGE_PNG = ContentType.of("image/png");

  /// The `image/svg+xml` content type.
  ContentType IMAGE_SVG = ContentType.of("image/svg+xml");

  /// The `image/webp` content type.
  ContentType IMAGE_WEBP = ContentType.of("image/webp");

  /// The `text/css; charset=utf-8` content type.
  ContentType TEXT_CSS = ContentType.of("text/css; charset=utf-8");

  /// The `text/html; charset=utf-8` content type.
  ContentType TEXT_HTML = ContentType.of("text/html; charset=utf-8");

  /// The `text/javascript; charset=utf-8` content type.
  ContentType TEXT_JAVASCRIPT = ContentType.of("text/javascript; charset=utf-8");

  /// The `text/plain; charset=utf-8` content type.
  ContentType TEXT_PLAIN = ContentType.of("text/plain; charset=utf-8");

  /// Returns a new content type instance with the specified full name.
  ///
  /// @param fullType the full type, such as `text/html; charset=utf-8` or
  ///        `application/json`
  ///
  /// @return a newly created content type instance
  ///
  /// @throws IllegalArgumentException if the full type is invalid
  static ContentType of(String fullType) {
    final ContentTypeParser parser;
    parser = new ContentTypeParser(fullType);

    return parser.parse();
  }

  /// Returns the charset of this content type or the specified default value
  /// if this content type does not declare a charset.
  ///
  /// @param defaultValue the value to return if this content type does not
  ///        declare a charset
  ///
  /// @return the charset of this content type or `defaultValue`
  ///
  /// @throws NullPointerException if `defaultValue` is `null`
  Charset charsetOr(Charset defaultValue);

  /// Returns the full name of this content type, such as `text/html;
  /// charset=utf-8` or `application/json`.
  ///
  /// @return the full name of this content type
  String fullType();

}

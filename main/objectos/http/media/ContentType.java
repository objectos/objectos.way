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

import objectox.http.media.ContentTypePojo;

/// Represents the value of a `Content-Type` HTTP header such as
/// `text/html; charset=utf-8` and `application/json`.
public sealed interface ContentType permits ContentTypePojo {

  /// The `application/octet-stream` content type.
  ContentType APPLICATION_OCTET_STREAM = ContentTypePojo.of0("application/octet-stream");

  /// The `image/jpeg` content type.
  ContentType IMAGE_JPEG = ContentTypePojo.of0("image/jpeg");

  /// The `image/png` content type.
  ContentType IMAGE_PNG = ContentTypePojo.of0("image/png");

  /// The `image/webp` content type.
  ContentType IMAGE_WEBP = ContentTypePojo.of0("image/webp");

  /// The `image/avif` content type.
  ContentType IMAGE_AVIF = ContentTypePojo.of0("image/avif");

  /// The `image/gif` content type.
  ContentType IMAGE_GIF = ContentTypePojo.of0("image/gif");

  /// The `image/svg+xml` content type.
  ContentType IMAGE_SVG = ContentTypePojo.of0("image/svg+xml");

  /// The `text/css; charset=utf-8` content type.
  ContentType TEXT_CSS = ContentTypePojo.of0("text/css; charset=utf-8");

  /// The `text/html; charset=utf-8` content type.
  ContentType TEXT_HTML = ContentTypePojo.of0("text/html; charset=utf-8");

  /// The `text/javascript; charset=utf-8` content type.
  ContentType TEXT_JAVASCRIPT = ContentTypePojo.of0("text/javascript; charset=utf-8");

  /// The `text/plain; charset=utf-8` content type.
  ContentType TEXT_PLAIN = ContentTypePojo.of0("text/plain; charset=utf-8");

  /// The `text/xml` content type.
  ContentType TEXT_XML = ContentTypePojo.of0("text/xml");

  /// Returns a new content type instance with the specified full name.
  ///
  /// @param fullType the full type, such as `text/html; charset=utf-8` or
  ///        `application/json`
  ///
  /// @return a newly created content type instance
  static ContentType of(String fullType) {
    return ContentTypePojo.of0(fullType);
  }

  /// Returns the full name of this content type, such as `text/html;
  /// charset=utf-8` or `application/json`.
  ///
  /// @return the full name of this content type
  String fullType();

}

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

public final class ContentTypeParser {

  private final String fullType;

  public ContentTypeParser(String fullType) {
    this.fullType = fullType;
  }

  public final ContentType parse() {
    final ContentTypeScanner scanner;
    scanner = new ContentTypeScanner(fullType);

    final ContentTypeParserType typeParser;
    typeParser = new ContentTypeParserType(scanner);

    typeParser.parse();

    final ContentTypeParserSubtype subtypeParser;
    subtypeParser = new ContentTypeParserSubtype(scanner);

    subtypeParser.parse();

    final ContentTypeParserParams paramsParser;
    paramsParser = new ContentTypeParserParams(scanner);

    final ContentTypeParams params;
    params = paramsParser.parse();

    final Charset charset;
    charset = params.charset();

    return new ContentTypePojo(fullType, charset);
  }

}

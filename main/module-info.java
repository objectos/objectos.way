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
/// Defines the Objectos Way API.
module objectos.way {
  exports objectos.css;
  exports objectos.dev;
  exports objectos.html;
  exports objectos.html.format;
  exports objectos.html.stream;
  exports objectos.html.markup;
  exports objectos.http;
  exports objectos.http.media;
  exports objectos.lang;
  exports objectos.script;
  exports objectos.way;

  requires transitive java.sql;
}
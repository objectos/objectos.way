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
package objectos.way.dev;

import java.nio.file.Path;
import objectos.css.StyleSheet;
import objectos.http.Handler;
import objectos.http.Request;
import objectos.http.RequestMethod;
import objectos.http.Result;
import objectos.http.Routing;
import objectos.http.StaticFile;
import objectos.http.media.Content;
import objectos.http.media.ContentType;
import objectos.notes.NoteSink;
import objectos.script.JsLibrary;
import objectos.way.App;

/// This class is not part of the Objectos Way JAR file. It is placed in the
/// main source tree to ease the development.
public final class DevModule {

  private final App.Injector injector;

  public DevModule(App.Injector injector) {
    this.injector = injector;
  }

  public final void configure(Routing r) {
    final ScriptModule scripts;
    scripts = new ScriptModule();

    scripts.configure(r);

    final JsLibrary library;
    library = JsLibrary.of();

    final String script;
    script = library.toString();

    final Content scriptContent;
    scriptContent = Content.of(ContentType.TEXT_JAVASCRIPT, script);

    final StaticFile scriptFile;
    scriptFile = StaticFile.of(scriptContent);

    r.at("/script.js", RequestMethod.GET, scriptFile);

    r.at("/styles.css", RequestMethod.GET, Handler.of(this::styles));
  }

  private Result styles(Request http) {
    final StyleSheet styleSheet;
    styleSheet = StyleSheet.create(opts -> {
      final NoteSink noteSink;
      noteSink = injector.getInstance(NoteSink.class);

      opts.noteSink(noteSink);

      final Path classOutput;
      classOutput = Path.of("work", "main");

      opts.scanDirectory(classOutput);
    });

    return Content.of(ContentType.TEXT_CSS, styleSheet::writeTo);
  }

}

/*
 * Copyright (C) 2025-2026 Objectos Software LTDA.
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

import static objectos.http.RequestMethod.GET;

import java.io.Reader;
import java.util.function.Consumer;
import objectos.html.Html;
import objectos.html.Template;
import objectos.html.format.Formatter;
import objectos.http.media.Content;
import objectos.http.media.ContentType;
import objectos.script.JsLibrary;

final class ServerTestHostMain implements Consumer<HostOptions> {

  @Override
  public final void accept(HostOptions opts) {
    opts.name("main.server.test");

    final Handler handler;
    handler = Handler.create(this::routes);

    opts.handler(handler);

    opts.staticFiles(files -> {
      files.withDefaultContentTypes();
    });
  }

  private static Content home() {
    final Home home;
    home = new Home();

    final Html html;
    html = home.compile();

    final Formatter formatter;
    formatter = Formatter.standard();

    final Reader reader;
    reader = html.openStream(formatter);

    return Content.of(ContentType.TEXT_HTML, reader);
  }

  private void routes(Routing r) {
    r.at("/", Redirection.movedPermanently("/index.html"));

    r.at("/index.html", GET, Handler.ofSupplier(ServerTestHostMain::home));

    final JsLibrary library;
    library = JsLibrary.of();

    final String script;
    script = library.toString();

    final Content scriptContent;
    scriptContent = Content.of(ContentType.TEXT_JAVASCRIPT, script);

    final StaticFile scriptFile;
    scriptFile = StaticFile.of(scriptContent);

    r.at("/script.js", scriptFile);
  }

  private static class Home extends Template {
    @Override
    protected void render() {
      doctype();
      h1(text("home"));
    }
  }

}

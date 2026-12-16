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

import java.io.IOException;
import java.lang.reflect.Method;
import objectos.dev.ReloadingFunction;
import objectos.dev.ReloadingHandler;
import objectos.http.Handler;
import objectos.http.Server;
import objectos.notes.Note0;
import objectos.notes.NoteLong1;
import objectos.notes.NoteMarker;
import objectos.notes.NoteSink;
import objectos.way.App;

/// This class is not part of the Objectos Way JAR file. It is placed in the
/// main source tree to ease the development.
public final class DevStart extends App.Bootstrap {

  public static final int TESTING_HTTP_PORT = 8003;

  public static void main(String[] args) {
    final DevStart start;
    start = new DevStart();

    start.start(args);
  }

  @Override
  protected final void bootstrap() {
    final long startTime;
    startTime = System.currentTimeMillis();

    final App.Injector injector;
    injector = App.Injector.create(this::injector);

    final NoteSink noteSink;
    noteSink = injector.getInstance(NoteSink.class);

    final App.ShutdownHook shutdownHook;
    shutdownHook = injector.getInstance(App.ShutdownHook.class);

    // Http.Handler
    final Handler serverHandler;
    serverHandler = serverHandler(injector);

    shutdownHook.registerIfPossible(serverHandler);

    // Http.Server
    try {
      final Server httpServer;
      httpServer = Server.create(opts -> {
        //opts.bufferSize(8192);

        opts.host(host -> {
          host.handler(serverHandler);

          host.staticFiles(files -> {
            files.withDefaultContentTypes();
          });
        });

        opts.noteSink(noteSink);

        opts.port(TESTING_HTTP_PORT);
      });

      shutdownHook.register(httpServer);
    } catch (IOException e) {
      throw App.serviceFailed("Http.Server", e);
    }

    // bootstrap end event
    final NoteLong1 totalTimeNote;
    totalTimeNote = NoteLong1.create(getClass(), "BT1", NoteMarker.INFO);

    final long totalTime;
    totalTime = System.currentTimeMillis() - startTime;

    noteSink.send(totalTimeNote, totalTime);
  }

  private void injector(App.Injector.Options ctx) {
    // NoteSink
    final NoteSink noteSink;
    noteSink = App.NoteSink.ofAppendable(System.out, opts -> {
      opts.filter(note -> {
        final String source;
        source = note.source();

        if (source.startsWith("objectos.way.dev")) {
          return true;
        }

        return note.hasAny(NoteMarker.ERROR, NoteMarker.WARN, NoteMarker.INFO);
      });
    });

    ctx.putInstance(NoteSink.class, noteSink);

    // bootstrap start event
    final Note0 startNote;
    startNote = Note0.create(getClass(), "BT0", NoteMarker.INFO);

    noteSink.send(startNote);

    // App.ShutdownHook
    final App.ShutdownHook shutdownHook;
    shutdownHook = App.ShutdownHook.create(opts -> {
      opts.noteSink(noteSink);
    });

    shutdownHook.registerIfPossible(noteSink);

    ctx.putInstance(App.ShutdownHook.class, shutdownHook);
  }

  private record Reloader(App.Injector injector) implements ReloadingFunction {
    @Override
    public final Handler reload(ClassLoader loader) throws Exception {
      final Class<?> bootClass;
      bootClass = loader.loadClass("objectos.way.DevBoot");

      final Method method;
      method = bootClass.getMethod("boot", App.Injector.class, Module.class);

      final Class<?> self;
      self = getClass();

      final Module original;
      original = self.getModule();

      final Object instance;
      instance = method.invoke(null, injector, original);

      return (Handler) instance;
    }
  }

  private Handler serverHandler(App.Injector injector) {
    try {
      return ReloadingHandler.create(opts -> {
        opts.moduleOf(DevStart.class);

        final NoteSink noteSink;
        noteSink = injector.getInstance(NoteSink.class);

        opts.noteSink(noteSink);

        final Reloader reloader;
        reloader = new Reloader(injector);

        opts.reloadingFunction(reloader);

        opts.withBinaryName(name -> {
          return name.startsWith("objectos.way.dev")
              || name.equals("objectos.way.DevBoot");
        });
      });
    } catch (IOException e) {
      throw App.serviceFailed("App.Reloader", e);
    }
  }

}

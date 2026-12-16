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
package objectox.http.srv;

import static org.testng.Assert.assertEquals;

import java.io.IOException;
import objectos.notes.Note1;
import objectos.notes.util.NoOpNoteSink;

final class ServerTaskYNoteSink extends NoOpNoteSink {

  IOException thrown;

  @Override
  public final <T1> void send(Note1<T1> note, T1 value2) {
    assertEquals(note.source(), ServerTask.class.getName());

    assertEquals(note.key(), "THR");

    thrown = (IOException) value2;
  }

}

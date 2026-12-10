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
package objectos.script.js;

import java.util.ArrayList;
import java.util.List;
import objectos.html.ScriptAction;
import objectox.script.js.JsAction1;
import objectox.script.js.JsActionN;

/// Represents an action or a sequence of actions to be executed by the
/// JS runtime.
public sealed abstract class JsAction implements ScriptAction
    permits
    JsAction1,
    JsActionN {

  protected JsAction() {}

  public static JsAction seq(JsAction first, JsAction second, JsAction[] more) {
    final List<JsAction1> list;
    list = new ArrayList<>();

    first.addTo(list);

    second.addTo(list);

    for (int idx = 0; idx < more.length; idx++) {
      more[idx].addTo(list);
    }

    return new JsActionN(
        List.copyOf(list)
    );
  }

  /// Returns the JSON encoded representation of this JS action.
  ///
  /// @return the JSON representation
  @Override
  public abstract String toString();

  protected abstract void addTo(List<JsAction1> list);

}

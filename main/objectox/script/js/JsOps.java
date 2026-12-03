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
package objectox.script.js;

import objectos.script.js.JsString;

/// Provides the Objectos Script runtime operation codes.
public final class JsOps {

  // operations
  public static final JsString AX = JsStringImpl.raw("AX"); // argsRead
  public static final JsString CR = JsStringImpl.raw("CR"); // contextRead
  public static final JsString CW = JsStringImpl.raw("CW"); // contextWrite
  public static final JsString EI = JsStringImpl.raw("EI"); // elementById
  public static final JsString ET = JsStringImpl.raw("ET"); // elementTarget
  public static final JsString FE = JsStringImpl.raw("FE"); // forEach
  public static final JsString FN = JsStringImpl.raw("FN"); // functionJs
  public static final JsString FO = JsStringImpl.raw("FO"); // follow
  public static final JsString GR = JsStringImpl.raw("GR"); // globalRead
  public static final JsString IF = JsStringImpl.raw("IF"); // if
  public static final JsString IU = JsStringImpl.raw("IU"); // invokeUnchecked
  public static final JsString IV = JsStringImpl.raw("IV"); // invokeVirtual
  public static final JsString JS = JsStringImpl.raw("JS"); // jsValue
  public static final JsString NO = JsStringImpl.raw("NO"); // no-op
  public static final JsString PO = JsStringImpl.raw("PO"); // popstate
  public static final JsString PR = JsStringImpl.raw("PR"); // propertyRead
  public static final JsString pr = JsStringImpl.raw("pr"); // propertyReadUnchecked
  public static final JsString PW = JsStringImpl.raw("PW"); // propertyWrite
  public static final JsString RE = JsStringImpl.raw("RE"); // render
  public static final JsString SU = JsStringImpl.raw("SU"); // submit
  public static final JsString TE = JsStringImpl.raw("TE"); // throwError
  public static final JsString TY = JsStringImpl.raw("TY"); // typeEnsure
  public static final JsString W1 = JsStringImpl.raw("W1"); // wayOne
  public static final JsString WS = JsStringImpl.raw("WS"); // waySeq

  // options
  public static final JsString HI = JsStringImpl.raw("HI"); // history (on-off)
  public static final JsString HU = JsStringImpl.raw("HU"); // history (url)
  public static final JsString RH = JsStringImpl.raw("RH"); // request header
  public static final JsString SE = JsStringImpl.raw("SE"); // scroll: element
  public static final JsString SO = JsStringImpl.raw("SO"); // scroll: off
  public static final JsString UP = JsStringImpl.raw("UP"); // update

  // types
  public static final JsString Array = JsStringImpl.raw("Array");

  private JsOps() {}

}

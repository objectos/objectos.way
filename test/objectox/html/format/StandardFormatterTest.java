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
package objectox.html.format;

import static org.testng.Assert.assertEquals;

import objectos.html.ScriptAction;
import objectos.html.stream.EndStartTagKind;
import objectos.html.stream.Event;
import objectos.script.Js;
import objectox.html.attr.AttributeName;
import objectox.html.elem.ElementName;
import objectox.html.stream.BeginStartTagEvent;
import objectox.html.stream.BeginTestableRowEvent;
import objectox.html.stream.EmitAttributeEvent;
import objectox.html.stream.EmitBooleanAttributeEvent;
import objectox.html.stream.EmitDoctypeEvent;
import objectox.html.stream.EmitEndTagEvent;
import objectox.html.stream.EmitRawEvent;
import objectox.html.stream.EmitScriptActionAttributeEvent;
import objectox.html.stream.EmitTestableCellEvent;
import objectox.html.stream.EmitTestableHeadingEvent;
import objectox.html.stream.EmitTextEvent;
import objectox.html.stream.EndDocumentEvent;
import objectox.html.stream.EndStartTagEvent;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class StandardFormatterTest {

  @DataProvider
  public Object[][] formatToProvider() {
    final ScriptAction action;
    action = Js.noop();

    return new Object[][] {
        {
            evts(new BeginStartTagEvent(0, ElementName.DIV)),
            """
            <div\
            """
        },
        {
            evts(new EndDocumentEvent(false)),
            ""
        },
        {
            evts(new EndDocumentEvent(true)),
            ""
        },
        {
            evts(new EndStartTagEvent(0, EndStartTagKind.ELEMENT)),
            """
            >\
            """
        },
        {
            evts(new EmitAttributeEvent(0, AttributeName.ID, "foo")),
            """
             id="foo"\
            """
        },
        {
            evts(new EmitAttributeEvent(0, AttributeName.ID, "a\"b&c<d>e")),
            """
             id="a&quot;b&amp;c&lt;d&gt;e"\
            """
        },
        {
            evts(new EmitBooleanAttributeEvent(0, AttributeName.AUTOFOCUS)),
            """
             autofocus\
            """
        },
        {
            evts(new EmitDoctypeEvent(0)),
            """
            <!DOCTYPE html>\
            """
        },
        {
            evts(new EmitEndTagEvent(0, ElementName.DIV)),
            """
            </div>\
            """
        },
        {
            evts(new EmitScriptActionAttributeEvent(0, AttributeName.ONCLICK, action)),
            """
             onclick='way.on(event,["NO"])'\
            """
        },
        {
            evts(new EmitRawEvent(0, "<br/>")),
            """
            <br/>\
            """
        },
        {
            evts(new EmitTextEvent(0, "<xml></xml>&copy;")),
            """
            &lt;xml&gt;&lt;/xml&gt;&amp;copy;\
            """
        },
        {
            evts(new EmitTextEvent(0, "a\nb")),
            """
            a
            b\
            """
        },
        {
            evts(new EmitTestableCellEvent(0, "foo")),
            ""
        },
        {
            evts(new EmitTestableHeadingEvent(0, 1, "foo")),
            ""
        },
        {
            evts(new BeginTestableRowEvent(0)),
            ""
        },
        {
            evts(
                new EmitTestableHeadingEvent(0, 1, "Heading 1"),
                new EmitTestableCellEvent(0, "1"),
                new EndDocumentEvent(false)
            ),
            ""
        },
        {
            evts(
                new BeginStartTagEvent(0, ElementName.DIV),
                new EmitAttributeEvent(0, AttributeName.ID, "foo"),
                new EmitBooleanAttributeEvent(0, AttributeName.AUTOFOCUS),
                new EmitScriptActionAttributeEvent(0, AttributeName.ONCLICK, action),
                new EndStartTagEvent(0, EndStartTagKind.ELEMENT),
                new EmitTextEvent(0, "Hello"),
                new EmitEndTagEvent(0, ElementName.DIV),
                new EndDocumentEvent(false)
            ),
            """
            <div id="foo" autofocus onclick='way.on(event,["NO"])'>Hello</div>
            """
        },
        {
            evts(
                new EmitAttributeEvent(0, AttributeName.ID, "foo"),
                new EmitBooleanAttributeEvent(0, AttributeName.AUTOFOCUS),
                new EmitScriptActionAttributeEvent(0, AttributeName.ONCLICK, action)
            ),
            """
             id="foo" autofocus onclick='way.on(event,["NO"])'\
            """
        },
        {
            evts(
                new EmitDoctypeEvent(0),
                new EmitTextEvent(0, "<xml></xml>&copy;"),
                new EmitRawEvent(0, "<br/>"),
                new EmitEndTagEvent(0, ElementName.DIV),
                new EndDocumentEvent(true)
            ),
            """
            <!DOCTYPE html>&lt;xml&gt;&lt;/xml&gt;&amp;copy;<br/></div>
            """
        }
    };
  }

  @Test(dataProvider = "formatToProvider")
  public void formatTo(Event[] events, String expected) {
    final StandardFormatter subject;
    subject = new StandardFormatter();

    final Output out;
    out = OutputY.create();

    for (Event event : events) {
      subject.formatTo(event, out);
    }

    final String actual;
    actual = out.toString();

    assertEquals(actual, expected);
  }

  private Event[] evts(Event... events) {
    return events;
  }

}

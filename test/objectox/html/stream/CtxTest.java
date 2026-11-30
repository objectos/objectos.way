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
package objectox.html.stream;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertTrue;
import static org.testng.Assert.fail;

import java.util.function.Function;
import objectox.html.IntSize;
import objectox.html.markup.HtmlBytes;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class CtxTest {

  @Test(description = """
  - emitted is false initially
  """)
  public void emitted01() {
    final Ctx ctx;
    ctx = CtxY.create(opts -> {
      opts.push(f -> {
        f.index = 0;
      });
    });

    assertFalse(ctx.emitted());
  }

  @Test(description = """
  - result event marks the context as emitted
  """)
  public void emitted02() {
    final Ctx ctx;
    ctx = CtxY.create(opts -> {
      opts.push(f -> {
        f.index = 0;
      });
    });

    ctx.result(new EmitTextEvent(0, "Ipsum"));

    assertTrue(ctx.emitted());
  }

  @Test(description = """
  - result null does not mark the context as emitted
  """)
  public void emitted03() {
    final Ctx ctx;
    ctx = CtxY.create(opts -> {
      opts.push(f -> {
        f.index = 0;
      });
    });

    ctx.result(null);

    assertFalse(ctx.emitted());
  }

  @DataProvider
  public Object[][] nextScanOpProvider() {
    return new Object[][] {
        {HtmlBytes.DOCTYPE, op(ctx -> new EmitDoctypeState(ctx))},

        {HtmlBytes.ELEMSTR8, op(ctx -> new BeginStartTagState(ctx, ScanLevel.TOP_LEVEL, ElementKind.REGULAR, IntSize.BIT8))},
        {HtmlBytes.ELEMVOID8, op(ctx -> new BeginStartTagState(ctx, ScanLevel.TOP_LEVEL, ElementKind.VOID, IntSize.BIT8))},

        {HtmlBytes.FRAGSTR, op(ctx -> new SkipState(ctx, 3))},
        {HtmlBytes.FRAGEND, op(ctx -> new ScanDocumentNodeState(ctx))},

        {HtmlBytes.TEXT8, op(ctx -> new EmitTextState(ctx, ScanLevel.TOP_LEVEL, IntSize.BIT8))},
        {HtmlBytes.TEXT16, op(ctx -> new EmitTextState(ctx, ScanLevel.TOP_LEVEL, IntSize.BIT16))},
        {HtmlBytes.TEXT24, op(ctx -> new EmitTextState(ctx, ScanLevel.TOP_LEVEL, IntSize.BIT24))},

        {HtmlBytes.RAW8, op(ctx -> new EmitRawState(ctx, ScanLevel.TOP_LEVEL, IntSize.BIT8))},
        {HtmlBytes.RAW16, op(ctx -> new EmitRawState(ctx, ScanLevel.TOP_LEVEL, IntSize.BIT16))},
        {HtmlBytes.RAW24, op(ctx -> new EmitRawState(ctx, ScanLevel.TOP_LEVEL, IntSize.BIT24))},

        {HtmlBytes.THEADING8, op(ctx -> new EmitTestableHeadingState(ctx, TestableLevel.TOP_LEVEL, IntSize.BIT8))},
        {HtmlBytes.THEADING16, op(ctx -> new EmitTestableHeadingState(ctx, TestableLevel.TOP_LEVEL, IntSize.BIT16))},
        {HtmlBytes.THEADING24, op(ctx -> new EmitTestableHeadingState(ctx, TestableLevel.TOP_LEVEL, IntSize.BIT24))},

        {HtmlBytes.TCELL8, op(ctx -> new EmitTestableCellState(ctx, TestableLevel.TOP_LEVEL, IntSize.BIT8))},
        {HtmlBytes.TCELL16, op(ctx -> new EmitTestableCellState(ctx, TestableLevel.TOP_LEVEL, IntSize.BIT16))},
        {HtmlBytes.TCELL24, op(ctx -> new EmitTestableCellState(ctx, TestableLevel.TOP_LEVEL, IntSize.BIT24))},

        {HtmlBytes.TITEM8, op(ctx -> new EmitTestableListItemState(ctx, TestableLevel.TOP_LEVEL, IntSize.BIT8))},
        {HtmlBytes.TITEM16, op(ctx -> new EmitTestableListItemState(ctx, TestableLevel.TOP_LEVEL, IntSize.BIT16))},
        {HtmlBytes.TITEM24, op(ctx -> new EmitTestableListItemState(ctx, TestableLevel.TOP_LEVEL, IntSize.BIT24))},

        {HtmlBytes.TPROP8, op(ctx -> new EmitTestablePropState(ctx, TestableLevel.TOP_LEVEL, IntSize.BIT8))},
        {HtmlBytes.TPROP16, op(ctx -> new EmitTestablePropState(ctx, TestableLevel.TOP_LEVEL, IntSize.BIT16))},
        {HtmlBytes.TPROP24, op(ctx -> new EmitTestablePropState(ctx, TestableLevel.TOP_LEVEL, IntSize.BIT24))},

        {HtmlBytes.TROW, op(ctx -> new BeginTestableRowState(ctx, ScanLevel.TOP_LEVEL))},
        {HtmlBytes.TLIST, op(ctx -> new BeginTestableListState(ctx, ScanLevel.TOP_LEVEL))},

        {HtmlBytes.xELEMSTR8, op(ctx -> new BeginStartTagState(ctx, ScanLevel.NESTED, ElementKind.REGULAR, IntSize.BIT8))},
        {HtmlBytes.xELEMVOID8, op(ctx -> new BeginStartTagState(ctx, ScanLevel.NESTED, ElementKind.VOID, IntSize.BIT8))},

        {HtmlBytes.xATTRIBUTE88, op(ctx -> new EmitAttributeState(ctx, IntSize.BIT8, IntSize.BIT8))},
        {HtmlBytes.xATTRIBUTE816, op(ctx -> new EmitAttributeState(ctx, IntSize.BIT8, IntSize.BIT16))},
        {HtmlBytes.xATTRIBUTE824, op(ctx -> new EmitAttributeState(ctx, IntSize.BIT8, IntSize.BIT24))},

        {HtmlBytes.xBOOLEAN8, op(ctx -> new EmitBooleanAttributeState(ctx, IntSize.BIT8))},

        {HtmlBytes.xJSACTION88, op(ctx -> new EmitScriptActionAttributeState(ctx, IntSize.BIT8, IntSize.BIT8))},
        {HtmlBytes.xJSACTION816, op(ctx -> new EmitScriptActionAttributeState(ctx, IntSize.BIT8, IntSize.BIT16))},
        {HtmlBytes.xJSACTION824, op(ctx -> new EmitScriptActionAttributeState(ctx, IntSize.BIT8, IntSize.BIT24))},

        {HtmlBytes.xFRAGSTR, op(ctx -> new SkipFragmentState(ctx))},

        {HtmlBytes.xTEXT8, op(ctx -> new EmitTextState(ctx, ScanLevel.NESTED, IntSize.BIT8))},
        {HtmlBytes.xTEXT16, op(ctx -> new EmitTextState(ctx, ScanLevel.NESTED, IntSize.BIT16))},
        {HtmlBytes.xTEXT24, op(ctx -> new EmitTextState(ctx, ScanLevel.NESTED, IntSize.BIT24))},

        {HtmlBytes.xRAW8, op(ctx -> new EmitRawState(ctx, ScanLevel.NESTED, IntSize.BIT8))},
        {HtmlBytes.xRAW16, op(ctx -> new EmitRawState(ctx, ScanLevel.NESTED, IntSize.BIT16))},
        {HtmlBytes.xRAW24, op(ctx -> new EmitRawState(ctx, ScanLevel.NESTED, IntSize.BIT24))},

        {HtmlBytes.xTHEADING8, op(ctx -> new EmitTestableHeadingState(ctx, TestableLevel.REGULAR, IntSize.BIT8))},
        {HtmlBytes.xTHEADING16, op(ctx -> new EmitTestableHeadingState(ctx, TestableLevel.REGULAR, IntSize.BIT16))},
        {HtmlBytes.xTHEADING24, op(ctx -> new EmitTestableHeadingState(ctx, TestableLevel.REGULAR, IntSize.BIT24))},

        {HtmlBytes.xTCELL8, op(ctx -> new EmitTestableCellState(ctx, TestableLevel.REGULAR, IntSize.BIT8))},
        {HtmlBytes.xTCELL16, op(ctx -> new EmitTestableCellState(ctx, TestableLevel.REGULAR, IntSize.BIT16))},
        {HtmlBytes.xTCELL24, op(ctx -> new EmitTestableCellState(ctx, TestableLevel.REGULAR, IntSize.BIT24))},

        {HtmlBytes.xTITEM8, op(ctx -> new EmitTestableListItemState(ctx, TestableLevel.REGULAR, IntSize.BIT8))},
        {HtmlBytes.xTITEM16, op(ctx -> new EmitTestableListItemState(ctx, TestableLevel.REGULAR, IntSize.BIT16))},
        {HtmlBytes.xTITEM24, op(ctx -> new EmitTestableListItemState(ctx, TestableLevel.REGULAR, IntSize.BIT24))},

        {HtmlBytes.xTPROP8, op(ctx -> new EmitTestablePropState(ctx, TestableLevel.REGULAR, IntSize.BIT8))},
        {HtmlBytes.xTPROP16, op(ctx -> new EmitTestablePropState(ctx, TestableLevel.REGULAR, IntSize.BIT16))},
        {HtmlBytes.xTPROP24, op(ctx -> new EmitTestablePropState(ctx, TestableLevel.REGULAR, IntSize.BIT24))},

        {HtmlBytes.xTROW, op(ctx -> new BeginTestableRowState(ctx, ScanLevel.NESTED))},
        {HtmlBytes.xTLIST, op(ctx -> new BeginTestableListState(ctx, ScanLevel.NESTED))},

        {HtmlBytes.oTHEADING8, op(ctx -> new EmitTestableHeadingState(ctx, TestableLevel.TEST_ONLY, IntSize.BIT8))},
        {HtmlBytes.oTHEADING16, op(ctx -> new EmitTestableHeadingState(ctx, TestableLevel.TEST_ONLY, IntSize.BIT16))},
        {HtmlBytes.oTHEADING24, op(ctx -> new EmitTestableHeadingState(ctx, TestableLevel.TEST_ONLY, IntSize.BIT24))},

        {HtmlBytes.oTCELL8, op(ctx -> new EmitTestableCellState(ctx, TestableLevel.TEST_ONLY, IntSize.BIT8))},
        {HtmlBytes.oTCELL16, op(ctx -> new EmitTestableCellState(ctx, TestableLevel.TEST_ONLY, IntSize.BIT16))},
        {HtmlBytes.oTCELL24, op(ctx -> new EmitTestableCellState(ctx, TestableLevel.TEST_ONLY, IntSize.BIT24))},

        {HtmlBytes.oTITEM8, op(ctx -> new EmitTestableListItemState(ctx, TestableLevel.TEST_ONLY, IntSize.BIT8))},
        {HtmlBytes.oTITEM16, op(ctx -> new EmitTestableListItemState(ctx, TestableLevel.TEST_ONLY, IntSize.BIT16))},
        {HtmlBytes.oTITEM24, op(ctx -> new EmitTestableListItemState(ctx, TestableLevel.TEST_ONLY, IntSize.BIT24))},

        {HtmlBytes.oTPROP8, op(ctx -> new EmitTestablePropState(ctx, TestableLevel.TEST_ONLY, IntSize.BIT8))},
        {HtmlBytes.oTPROP16, op(ctx -> new EmitTestablePropState(ctx, TestableLevel.TEST_ONLY, IntSize.BIT16))},
        {HtmlBytes.oTPROP24, op(ctx -> new EmitTestablePropState(ctx, TestableLevel.TEST_ONLY, IntSize.BIT24))}
    };
  }

  @Test(dataProvider = "nextScanOpProvider", description = """
  - reads the next code byte
  - returns the state corresponding to it
  """)
  public void nextScanOp(byte code, Function<Ctx, ScanOp> factory) {
    final Ctx ctx;
    ctx = CtxY.create(opts -> {
      opts.addByte(code);

      opts.push(f -> {
        f.index = 0;
      });
    });

    final ScanOp res;
    res = ctx.nextScanOp();

    final Ctx expectedCtx;
    expectedCtx = CtxY.create(opts -> {
      opts.addByte(code);

      opts.push(f -> {
        f.index = 1;
      });
    });

    assertEquals(ctx, expectedCtx);

    assertEquals(res, factory.apply(expectedCtx));
  }

  @Test(description = """
  - unknown code byte
  - throws IllegalArgumentException
  """)
  public void nextScanOpMalformed() {
    final Ctx ctx;
    ctx = CtxY.create(opts -> {
      opts.addByte(HtmlBytes.VALUES8);

      opts.push(f -> {
        f.index = 0;
      });
    });

    try {
      ctx.nextScanOp();

      fail();
    } catch (IllegalArgumentException e) {
      final String msg;
      msg = e.getMessage();

      assertEquals(msg, "Invalid compiled HTML code");
    }
  }

  private Function<Ctx, ScanOp> op(Function<Ctx, ScanOp> factory) {
    return factory;
  }

}

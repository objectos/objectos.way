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
package objectox.http.handler;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertSame;

import java.util.List;
import java.util.Map;
import objectos.http.Handler;
import objectos.http.Request;
import objectos.http.Result;
import objectos.http.media.Content;
import objectos.http.media.ContentType;
import objectox.http.req.RequestPojo;
import org.testng.annotations.Test;

public class HandlerRouteTest {

  private final Content content = Content.of(ContentType.TEXT_PLAIN, "Cond");

  private final Handler handler = new HandlerResult(content);

  @Test(description = "pass-through when condition => false")
  public void handle01() {
    final Request req;
    req = Request.create(opts -> opts.path("/other"));

    final List<Segment> segments;
    segments = List.of(new SegmentExact("/test"));

    final Handler subject;
    subject = new HandlerRoute(segments, handler);

    final Result res;
    res = subject.handle(req);

    assertEquals(req.attr(RequestPojo.PATH_PARAMS), null);

    assertSame(res, req);
  }

  @Test(description = "delegate when condition => true")
  public void handle02() {
    final Request req;
    req = Request.create(opts -> opts.path("/test"));

    final List<Segment> segments;
    segments = List.of(new SegmentExact("/test"));

    final Handler subject;
    subject = new HandlerRoute(segments, handler);

    final Result res;
    res = subject.handle(req);

    assertEquals(req.attr(RequestPojo.PATH_PARAMS), null);

    assertSame(res, content);
  }

  @Test(description = "Path parameters")
  public void handle03() {
    final Request req;
    req = Request.create(opts -> opts.path("/test/abc"));

    final List<Segment> segments;
    segments = List.of(new SegmentRegion("/test/"), new SegmentParamLast("foo"));

    final Handler subject;
    subject = new HandlerRoute(segments, handler);

    final Result res;
    res = subject.handle(req);

    assertEquals(req.attr(RequestPojo.PATH_PARAMS), Map.of("foo", "abc"));

    assertSame(res, content);
  }

}

package io.netty.handler.codec.http2;

import io.netty.handler.codec.http2.Http2Stream;

/* JADX INFO: loaded from: classes7.dex */
public interface Http2FrameStream {
    int id();

    Http2Stream.State state();
}

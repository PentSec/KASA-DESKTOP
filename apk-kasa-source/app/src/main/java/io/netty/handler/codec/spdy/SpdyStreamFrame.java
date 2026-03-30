package io.netty.handler.codec.spdy;

/* JADX INFO: loaded from: classes7.dex */
public interface SpdyStreamFrame extends a {
    boolean isLast();

    SpdyStreamFrame setLast(boolean z11);

    SpdyStreamFrame setStreamId(int i11);

    int streamId();
}

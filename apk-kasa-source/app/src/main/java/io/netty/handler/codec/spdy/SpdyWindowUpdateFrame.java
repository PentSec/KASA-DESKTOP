package io.netty.handler.codec.spdy;

/* JADX INFO: loaded from: classes7.dex */
public interface SpdyWindowUpdateFrame extends a {
    int deltaWindowSize();

    SpdyWindowUpdateFrame setDeltaWindowSize(int i11);

    SpdyWindowUpdateFrame setStreamId(int i11);

    int streamId();
}

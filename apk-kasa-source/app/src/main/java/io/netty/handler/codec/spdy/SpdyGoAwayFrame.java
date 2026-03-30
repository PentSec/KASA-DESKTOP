package io.netty.handler.codec.spdy;

/* JADX INFO: loaded from: classes7.dex */
public interface SpdyGoAwayFrame extends a {
    int lastGoodStreamId();

    SpdyGoAwayFrame setLastGoodStreamId(int i11);

    SpdyGoAwayFrame setStatus(SpdySessionStatus spdySessionStatus);

    SpdySessionStatus status();
}

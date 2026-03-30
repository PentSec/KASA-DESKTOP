package io.netty.handler.codec.http2;

/* JADX INFO: loaded from: classes7.dex */
public interface Http2FrameSizePolicy {
    int maxFrameSize();

    void maxFrameSize(int i11) throws Http2Exception;
}

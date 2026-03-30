package io.netty.handler.codec.http2;

import io.netty.buffer.ByteBuf;

/* JADX INFO: loaded from: classes7.dex */
public interface Http2HeadersDecoder {

    public interface Configuration {
        long maxHeaderListSize();

        void maxHeaderListSize(long j11, long j12) throws Http2Exception;

        long maxHeaderListSizeGoAway();

        long maxHeaderTableSize();

        void maxHeaderTableSize(long j11) throws Http2Exception;
    }

    Configuration configuration();

    Http2Headers decodeHeaders(int i11, ByteBuf byteBuf) throws Http2Exception;
}

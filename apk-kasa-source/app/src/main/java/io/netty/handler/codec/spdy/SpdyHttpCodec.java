package io.netty.handler.codec.spdy;

import io.netty.channel.CombinedChannelDuplexHandler;

/* JADX INFO: loaded from: classes7.dex */
public final class SpdyHttpCodec extends CombinedChannelDuplexHandler<SpdyHttpDecoder, SpdyHttpEncoder> {
    public SpdyHttpCodec(SpdyVersion spdyVersion, int i11) {
        super(new SpdyHttpDecoder(spdyVersion, i11), new SpdyHttpEncoder(spdyVersion));
    }

    public SpdyHttpCodec(SpdyVersion spdyVersion, int i11, boolean z11) {
        super(new SpdyHttpDecoder(spdyVersion, i11, z11), new SpdyHttpEncoder(spdyVersion));
    }
}

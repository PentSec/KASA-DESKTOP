package io.netty.handler.codec.http2;

import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelPromise;
import io.netty.handler.codec.http.EmptyHttpHeaders;
import io.netty.handler.codec.http.FullHttpMessage;
import io.netty.handler.codec.http.HttpContent;
import io.netty.handler.codec.http.HttpHeaders;
import io.netty.handler.codec.http.HttpMessage;
import io.netty.handler.codec.http.LastHttpContent;
import io.netty.handler.codec.http2.Http2CodecUtil;
import io.netty.handler.codec.http2.HttpConversionUtil;
import io.netty.util.ReferenceCountUtil;

/* JADX INFO: loaded from: classes7.dex */
public class HttpToHttp2ConnectionHandler extends Http2ConnectionHandler {
    private int currentStreamId;
    private final boolean validateHeaders;

    protected HttpToHttp2ConnectionHandler(Http2ConnectionDecoder http2ConnectionDecoder, Http2ConnectionEncoder http2ConnectionEncoder, Http2Settings http2Settings, boolean z11) {
        super(http2ConnectionDecoder, http2ConnectionEncoder, http2Settings);
        this.validateHeaders = z11;
    }

    private int getStreamId(HttpHeaders httpHeaders) throws Exception {
        return httpHeaders.getInt(HttpConversionUtil.ExtensionHeaderNames.STREAM_ID.text(), connection().local().incrementAndGetNextStreamId());
    }

    private static void writeHeaders(ChannelHandlerContext channelHandlerContext, Http2ConnectionEncoder http2ConnectionEncoder, int i11, HttpHeaders httpHeaders, Http2Headers http2Headers, boolean z11, Http2CodecUtil.SimpleChannelPromiseAggregator simpleChannelPromiseAggregator) {
        http2ConnectionEncoder.writeHeaders(channelHandlerContext, i11, http2Headers, httpHeaders.getInt(HttpConversionUtil.ExtensionHeaderNames.STREAM_DEPENDENCY_ID.text(), 0), httpHeaders.getShort(HttpConversionUtil.ExtensionHeaderNames.STREAM_WEIGHT.text(), (short) 16), false, 0, z11, simpleChannelPromiseAggregator.newPromise());
    }

    @Override // io.netty.handler.codec.http2.Http2ConnectionHandler, io.netty.channel.ChannelOutboundHandler
    public void write(ChannelHandlerContext channelHandlerContext, Object obj, ChannelPromise channelPromise) {
        boolean z11;
        boolean z12;
        HttpHeaders httpHeaders;
        Http2Headers http2Headers;
        boolean z13;
        if (!(obj instanceof HttpMessage) && !(obj instanceof HttpContent)) {
            channelHandlerContext.write(obj, channelPromise);
            return;
        }
        Http2CodecUtil.SimpleChannelPromiseAggregator simpleChannelPromiseAggregator = new Http2CodecUtil.SimpleChannelPromiseAggregator(channelPromise, channelHandlerContext.channel(), channelHandlerContext.executor());
        boolean z14 = true;
        try {
            Http2ConnectionEncoder http2ConnectionEncoderEncoder = encoder();
            z11 = false;
            if (obj instanceof HttpMessage) {
                HttpMessage httpMessage = (HttpMessage) obj;
                this.currentStreamId = getStreamId(httpMessage.headers());
                Http2Headers http2Headers2 = HttpConversionUtil.toHttp2Headers(httpMessage, this.validateHeaders);
                z12 = (obj instanceof FullHttpMessage) && !((FullHttpMessage) obj).content().isReadable();
                writeHeaders(channelHandlerContext, http2ConnectionEncoderEncoder, this.currentStreamId, httpMessage.headers(), http2Headers2, z12, simpleChannelPromiseAggregator);
            } else {
                z12 = false;
            }
            if (!z12 && (obj instanceof HttpContent)) {
                EmptyHttpHeaders emptyHttpHeaders = EmptyHttpHeaders.INSTANCE;
                EmptyHttp2Headers emptyHttp2Headers = EmptyHttp2Headers.INSTANCE;
                if (obj instanceof LastHttpContent) {
                    HttpHeaders httpHeadersTrailingHeaders = ((LastHttpContent) obj).trailingHeaders();
                    httpHeaders = httpHeadersTrailingHeaders;
                    http2Headers = HttpConversionUtil.toHttp2Headers(httpHeadersTrailingHeaders, this.validateHeaders);
                    z13 = true;
                } else {
                    httpHeaders = emptyHttpHeaders;
                    http2Headers = emptyHttp2Headers;
                    z13 = false;
                }
                http2ConnectionEncoderEncoder.writeData(channelHandlerContext, this.currentStreamId, ((HttpContent) obj).content(), 0, z13 && httpHeaders.isEmpty(), simpleChannelPromiseAggregator.newPromise());
                try {
                    if (!httpHeaders.isEmpty()) {
                        writeHeaders(channelHandlerContext, http2ConnectionEncoderEncoder, this.currentStreamId, httpHeaders, http2Headers, true, simpleChannelPromiseAggregator);
                    }
                    z14 = false;
                } catch (Throwable th2) {
                    th = th2;
                    try {
                        onError(channelHandlerContext, true, th);
                        simpleChannelPromiseAggregator.setFailure(th);
                    } finally {
                        if (z11) {
                            ReferenceCountUtil.release(obj);
                        }
                        simpleChannelPromiseAggregator.doneAllocatingPromises();
                    }
                }
            }
        } catch (Throwable th3) {
            th = th3;
            z11 = true;
        }
        if (z14) {
        }
    }

    protected HttpToHttp2ConnectionHandler(Http2ConnectionDecoder http2ConnectionDecoder, Http2ConnectionEncoder http2ConnectionEncoder, Http2Settings http2Settings, boolean z11, boolean z12) {
        super(http2ConnectionDecoder, http2ConnectionEncoder, http2Settings, z12);
        this.validateHeaders = z11;
    }
}

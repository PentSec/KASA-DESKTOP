package io.netty.handler.codec.http2;

import io.netty.buffer.ByteBufAllocator;
import io.netty.buffer.Unpooled;
import io.netty.channel.Channel;
import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.MessageToMessageCodec;
import io.netty.handler.codec.http.DefaultHttpContent;
import io.netty.handler.codec.http.DefaultLastHttpContent;
import io.netty.handler.codec.http.FullHttpMessage;
import io.netty.handler.codec.http.HttpHeaderNames;
import io.netty.handler.codec.http.HttpHeaderValues;
import io.netty.handler.codec.http.HttpMessage;
import io.netty.handler.codec.http.HttpObject;
import io.netty.handler.codec.http.HttpRequest;
import io.netty.handler.codec.http.HttpResponseStatus;
import io.netty.handler.codec.http.HttpScheme;
import io.netty.handler.codec.http.HttpUtil;
import io.netty.handler.codec.http.HttpVersion;
import io.netty.handler.codec.http.LastHttpContent;
import io.netty.handler.codec.http2.HttpConversionUtil;
import io.netty.handler.ssl.SslHandler;
import io.netty.util.Attribute;
import io.netty.util.AttributeKey;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
@ChannelHandler.a
public class Http2StreamFrameToHttpObjectCodec extends MessageToMessageCodec<Http2StreamFrame, HttpObject> {
    private static final AttributeKey<HttpScheme> SCHEME_ATTR_KEY = AttributeKey.valueOf(HttpScheme.class, "STREAMFRAMECODEC_SCHEME");
    private final boolean isServer;
    private final boolean validateHeaders;

    public Http2StreamFrameToHttpObjectCodec(boolean z11, boolean z12) {
        this.isServer = z11;
        this.validateHeaders = z12;
    }

    private static Channel connectionChannel(ChannelHandlerContext channelHandlerContext) {
        Channel channel = channelHandlerContext.channel();
        return channel instanceof Http2StreamChannel ? channel.parent() : channel;
    }

    private static HttpScheme connectionScheme(ChannelHandlerContext channelHandlerContext) {
        HttpScheme httpScheme = connectionSchemeAttribute(channelHandlerContext).get();
        return httpScheme == null ? HttpScheme.HTTP : httpScheme;
    }

    private static Attribute<HttpScheme> connectionSchemeAttribute(ChannelHandlerContext channelHandlerContext) {
        return connectionChannel(channelHandlerContext).attr(SCHEME_ATTR_KEY);
    }

    private void encodeLastContent(LastHttpContent lastHttpContent, List<Object> list) {
        boolean z11 = !(lastHttpContent instanceof FullHttpMessage) && lastHttpContent.trailingHeaders().isEmpty();
        if (lastHttpContent.content().isReadable() || z11) {
            list.add(new DefaultHttp2DataFrame(lastHttpContent.content().retain(), lastHttpContent.trailingHeaders().isEmpty()));
        }
        if (lastHttpContent.trailingHeaders().isEmpty()) {
            return;
        }
        list.add(new DefaultHttp2HeadersFrame(HttpConversionUtil.toHttp2Headers(lastHttpContent.trailingHeaders(), this.validateHeaders), true));
    }

    private FullHttpMessage newFullMessage(int i11, Http2Headers http2Headers, ByteBufAllocator byteBufAllocator) throws Http2Exception {
        return this.isServer ? HttpConversionUtil.toFullHttpRequest(i11, http2Headers, byteBufAllocator, this.validateHeaders) : HttpConversionUtil.toFullHttpResponse(i11, http2Headers, byteBufAllocator, this.validateHeaders);
    }

    private HttpMessage newMessage(int i11, Http2Headers http2Headers) throws Http2Exception {
        return this.isServer ? HttpConversionUtil.toHttpRequest(i11, http2Headers, this.validateHeaders) : HttpConversionUtil.toHttpResponse(i11, http2Headers, this.validateHeaders);
    }

    private Http2Headers toHttp2Headers(ChannelHandlerContext channelHandlerContext, HttpMessage httpMessage) {
        if (httpMessage instanceof HttpRequest) {
            httpMessage.headers().set(HttpConversionUtil.ExtensionHeaderNames.SCHEME.text(), connectionScheme(channelHandlerContext));
        }
        return HttpConversionUtil.toHttp2Headers(httpMessage, this.validateHeaders);
    }

    @Override // io.netty.handler.codec.MessageToMessageCodec
    public boolean acceptInboundMessage(Object obj) throws Exception {
        return (obj instanceof Http2HeadersFrame) || (obj instanceof Http2DataFrame);
    }

    @Override // io.netty.handler.codec.MessageToMessageCodec
    protected /* bridge */ /* synthetic */ void decode(ChannelHandlerContext channelHandlerContext, Http2StreamFrame http2StreamFrame, List list) throws Exception {
        decode2(channelHandlerContext, http2StreamFrame, (List<Object>) list);
    }

    @Override // io.netty.handler.codec.MessageToMessageCodec
    protected /* bridge */ /* synthetic */ void encode(ChannelHandlerContext channelHandlerContext, HttpObject httpObject, List list) throws Exception {
        encode2(channelHandlerContext, httpObject, (List<Object>) list);
    }

    @Override // io.netty.channel.ChannelHandlerAdapter, io.netty.channel.ChannelHandler
    public void handlerAdded(ChannelHandlerContext channelHandlerContext) throws Exception {
        super.handlerAdded(channelHandlerContext);
        Attribute<HttpScheme> attributeConnectionSchemeAttribute = connectionSchemeAttribute(channelHandlerContext);
        if (attributeConnectionSchemeAttribute.get() == null) {
            attributeConnectionSchemeAttribute.set(isSsl(channelHandlerContext) ? HttpScheme.HTTPS : HttpScheme.HTTP);
        }
    }

    protected boolean isSsl(ChannelHandlerContext channelHandlerContext) {
        return connectionChannel(channelHandlerContext).pipeline().get(SslHandler.class) != null;
    }

    /* JADX INFO: renamed from: decode, reason: avoid collision after fix types in other method */
    protected void decode2(ChannelHandlerContext channelHandlerContext, Http2StreamFrame http2StreamFrame, List<Object> list) throws Exception {
        if (!(http2StreamFrame instanceof Http2HeadersFrame)) {
            if (http2StreamFrame instanceof Http2DataFrame) {
                Http2DataFrame http2DataFrame = (Http2DataFrame) http2StreamFrame;
                if (http2DataFrame.isEndStream()) {
                    list.add(new DefaultLastHttpContent(http2DataFrame.content().retain(), this.validateHeaders));
                    return;
                } else {
                    list.add(new DefaultHttpContent(http2DataFrame.content().retain()));
                    return;
                }
            }
            return;
        }
        Http2HeadersFrame http2HeadersFrame = (Http2HeadersFrame) http2StreamFrame;
        Http2Headers http2HeadersHeaders = http2HeadersFrame.headers();
        Http2FrameStream http2FrameStreamStream = http2HeadersFrame.stream();
        int iId = http2FrameStreamStream == null ? 0 : http2FrameStreamStream.id();
        CharSequence charSequenceStatus = http2HeadersHeaders.status();
        if (charSequenceStatus != null && HttpResponseStatus.CONTINUE.codeAsText().contentEquals(charSequenceStatus)) {
            list.add(newFullMessage(iId, http2HeadersHeaders, channelHandlerContext.alloc()));
            return;
        }
        if (!http2HeadersFrame.isEndStream()) {
            HttpMessage httpMessageNewMessage = newMessage(iId, http2HeadersHeaders);
            if (!HttpUtil.isContentLengthSet(httpMessageNewMessage)) {
                httpMessageNewMessage.headers().add(HttpHeaderNames.TRANSFER_ENCODING, HttpHeaderValues.CHUNKED);
            }
            list.add(httpMessageNewMessage);
            return;
        }
        if (http2HeadersHeaders.method() != null || charSequenceStatus != null) {
            list.add(newFullMessage(iId, http2HeadersHeaders, channelHandlerContext.alloc()));
            return;
        }
        DefaultLastHttpContent defaultLastHttpContent = new DefaultLastHttpContent(Unpooled.EMPTY_BUFFER, this.validateHeaders);
        HttpConversionUtil.addHttp2ToHttpHeaders(iId, http2HeadersHeaders, defaultLastHttpContent.trailingHeaders(), HttpVersion.HTTP_1_1, true, true);
        list.add(defaultLastHttpContent);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0068  */
    /* JADX INFO: renamed from: encode, reason: avoid collision after fix types in other method */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void encode2(io.netty.channel.ChannelHandlerContext r5, io.netty.handler.codec.http.HttpObject r6, java.util.List<java.lang.Object> r7) throws java.lang.Exception {
        /*
            r4 = this;
            boolean r0 = r6 instanceof io.netty.handler.codec.http.HttpResponse
            r1 = 0
            if (r0 == 0) goto L40
            r0 = r6
            io.netty.handler.codec.http.HttpResponse r0 = (io.netty.handler.codec.http.HttpResponse) r0
            io.netty.handler.codec.http.HttpResponseStatus r2 = r0.status()
            io.netty.handler.codec.http.HttpResponseStatus r3 = io.netty.handler.codec.http.HttpResponseStatus.CONTINUE
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L40
            boolean r6 = r0 instanceof io.netty.handler.codec.http.FullHttpResponse
            if (r6 == 0) goto L25
            io.netty.handler.codec.http2.Http2Headers r5 = r4.toHttp2Headers(r5, r0)
            io.netty.handler.codec.http2.DefaultHttp2HeadersFrame r6 = new io.netty.handler.codec.http2.DefaultHttp2HeadersFrame
            r6.<init>(r5, r1)
            r7.add(r6)
            return
        L25:
            io.netty.handler.codec.EncoderException r5 = new io.netty.handler.codec.EncoderException
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.lang.String r7 = r3.toString()
            r6.append(r7)
            java.lang.String r7 = " must be a FullHttpResponse"
            r6.append(r7)
            java.lang.String r6 = r6.toString()
            r5.<init>(r6)
            throw r5
        L40:
            boolean r0 = r6 instanceof io.netty.handler.codec.http.HttpMessage
            if (r0 == 0) goto L71
            r0 = r6
            io.netty.handler.codec.http.HttpMessage r0 = (io.netty.handler.codec.http.HttpMessage) r0
            io.netty.handler.codec.http2.Http2Headers r5 = r4.toHttp2Headers(r5, r0)
            boolean r0 = r6 instanceof io.netty.handler.codec.http.FullHttpMessage
            if (r0 == 0) goto L68
            r0 = r6
            io.netty.handler.codec.http.FullHttpMessage r0 = (io.netty.handler.codec.http.FullHttpMessage) r0
            io.netty.buffer.ByteBuf r2 = r0.content()
            boolean r2 = r2.isReadable()
            if (r2 != 0) goto L68
            io.netty.handler.codec.http.HttpHeaders r0 = r0.trailingHeaders()
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L68
            r0 = 1
            goto L69
        L68:
            r0 = r1
        L69:
            io.netty.handler.codec.http2.DefaultHttp2HeadersFrame r2 = new io.netty.handler.codec.http2.DefaultHttp2HeadersFrame
            r2.<init>(r5, r0)
            r7.add(r2)
        L71:
            boolean r5 = r6 instanceof io.netty.handler.codec.http.LastHttpContent
            if (r5 == 0) goto L7b
            io.netty.handler.codec.http.LastHttpContent r6 = (io.netty.handler.codec.http.LastHttpContent) r6
            r4.encodeLastContent(r6, r7)
            goto L91
        L7b:
            boolean r5 = r6 instanceof io.netty.handler.codec.http.HttpContent
            if (r5 == 0) goto L91
            io.netty.handler.codec.http.HttpContent r6 = (io.netty.handler.codec.http.HttpContent) r6
            io.netty.handler.codec.http2.DefaultHttp2DataFrame r5 = new io.netty.handler.codec.http2.DefaultHttp2DataFrame
            io.netty.buffer.ByteBuf r6 = r6.content()
            io.netty.buffer.ByteBuf r6 = r6.retain()
            r5.<init>(r6, r1)
            r7.add(r5)
        L91:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.netty.handler.codec.http2.Http2StreamFrameToHttpObjectCodec.encode2(io.netty.channel.ChannelHandlerContext, io.netty.handler.codec.http.HttpObject, java.util.List):void");
    }

    public Http2StreamFrameToHttpObjectCodec(boolean z11) {
        this(z11, true);
    }
}

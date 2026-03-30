package io.netty.handler.ssl;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.util.CharsetUtil;
import io.netty.util.concurrent.Future;
import java.util.Locale;

/* JADX INFO: loaded from: classes7.dex */
public abstract class AbstractSniHandler<T> extends SslClientHelloHandler<T> {
    private String hostname;

    private static String extractSniHostname(ByteBuf byteBuf) {
        int i11 = byteBuf.readerIndex();
        int iWriterIndex = byteBuf.writerIndex();
        int i12 = i11 + 34;
        if (iWriterIndex - i12 < 6) {
            return null;
        }
        int unsignedByte = i12 + byteBuf.getUnsignedByte(i12) + 1;
        int unsignedShort = unsignedByte + byteBuf.getUnsignedShort(unsignedByte) + 2;
        int unsignedByte2 = unsignedShort + byteBuf.getUnsignedByte(unsignedShort) + 1;
        int unsignedShort2 = byteBuf.getUnsignedShort(unsignedByte2);
        int i13 = unsignedByte2 + 2;
        int i14 = unsignedShort2 + i13;
        if (i14 > iWriterIndex) {
            return null;
        }
        while (i14 - i13 >= 4) {
            int unsignedShort3 = byteBuf.getUnsignedShort(i13);
            int i15 = i13 + 2;
            int unsignedShort4 = byteBuf.getUnsignedShort(i15);
            int i16 = i15 + 2;
            if (i14 - i16 < unsignedShort4) {
                return null;
            }
            if (unsignedShort3 == 0) {
                int i17 = i16 + 2;
                if (i14 - i17 < 3) {
                    return null;
                }
                short unsignedByte3 = byteBuf.getUnsignedByte(i17);
                int i18 = i17 + 1;
                if (unsignedByte3 != 0) {
                    return null;
                }
                int unsignedShort5 = byteBuf.getUnsignedShort(i18);
                int i19 = i18 + 2;
                if (i14 - i19 < unsignedShort5) {
                    return null;
                }
                return byteBuf.toString(i19, unsignedShort5, CharsetUtil.US_ASCII).toLowerCase(Locale.US);
            }
            i13 = i16 + unsignedShort4;
        }
        return null;
    }

    private void fireSniCompletionEvent(ChannelHandlerContext channelHandlerContext, String str, Future<T> future) {
        Throwable thCause = future.cause();
        if (thCause == null) {
            channelHandlerContext.fireUserEventTriggered((Object) new SniCompletionEvent(str));
        } else {
            channelHandlerContext.fireUserEventTriggered((Object) new SniCompletionEvent(str, thCause));
        }
    }

    @Override // io.netty.handler.ssl.SslClientHelloHandler
    protected Future<T> lookup(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf) throws Exception {
        String strExtractSniHostname = byteBuf == null ? null : extractSniHostname(byteBuf);
        this.hostname = strExtractSniHostname;
        return lookup(channelHandlerContext, strExtractSniHostname);
    }

    protected abstract Future<T> lookup(ChannelHandlerContext channelHandlerContext, String str) throws Exception;

    @Override // io.netty.handler.ssl.SslClientHelloHandler
    protected void onLookupComplete(ChannelHandlerContext channelHandlerContext, Future<T> future) throws Exception {
        fireSniCompletionEvent(channelHandlerContext, this.hostname, future);
        onLookupComplete(channelHandlerContext, this.hostname, future);
    }

    protected abstract void onLookupComplete(ChannelHandlerContext channelHandlerContext, String str, Future<T> future) throws Exception;
}

package io.netty.handler.codec.http.websocketx;

import androidx.databinding.library.baseAdapters.BR;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.MessageToMessageEncoder;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
@ChannelHandler.a
public class WebSocket00FrameEncoder extends MessageToMessageEncoder<WebSocketFrame> implements b {
    private static final ByteBuf _0X00 = Unpooled.unreleasableBuffer(Unpooled.directBuffer(1, 1).writeByte(0));
    private static final ByteBuf _0XFF = Unpooled.unreleasableBuffer(Unpooled.directBuffer(1, 1).writeByte(-1));
    private static final ByteBuf _0XFF_0X00 = Unpooled.unreleasableBuffer(Unpooled.directBuffer(2, 2).writeByte(-1).writeByte(0));

    @Override // io.netty.handler.codec.MessageToMessageEncoder
    protected /* bridge */ /* synthetic */ void encode(ChannelHandlerContext channelHandlerContext, WebSocketFrame webSocketFrame, List list) throws Exception {
        encode2(channelHandlerContext, webSocketFrame, (List<Object>) list);
    }

    /* JADX INFO: renamed from: encode, reason: avoid collision after fix types in other method */
    protected void encode2(ChannelHandlerContext channelHandlerContext, WebSocketFrame webSocketFrame, List<Object> list) throws Exception {
        if (webSocketFrame instanceof TextWebSocketFrame) {
            ByteBuf byteBufContent = webSocketFrame.content();
            list.add(_0X00.duplicate());
            list.add(byteBufContent.retain());
            list.add(_0XFF.duplicate());
            return;
        }
        if (webSocketFrame instanceof CloseWebSocketFrame) {
            list.add(_0XFF_0X00.duplicate());
            return;
        }
        ByteBuf byteBufContent2 = webSocketFrame.content();
        int i11 = byteBufContent2.readableBytes();
        ByteBuf byteBufBuffer = channelHandlerContext.alloc().buffer(5);
        try {
            byteBufBuffer.writeByte(-128);
            int i12 = (i11 >>> 28) & BR.liveTagVisible;
            int i13 = (i11 >>> 14) & BR.liveTagVisible;
            int i14 = (i11 >>> 7) & BR.liveTagVisible;
            int i15 = i11 & BR.liveTagVisible;
            if (i12 != 0) {
                byteBufBuffer.writeByte(i12 | 128);
                byteBufBuffer.writeByte(i13 | 128);
                byteBufBuffer.writeByte(i14 | 128);
                byteBufBuffer.writeByte(i15);
            } else if (i13 != 0) {
                byteBufBuffer.writeByte(i13 | 128);
                byteBufBuffer.writeByte(i14 | 128);
                byteBufBuffer.writeByte(i15);
            } else if (i14 == 0) {
                byteBufBuffer.writeByte(i15);
            } else {
                byteBufBuffer.writeByte(i14 | 128);
                byteBufBuffer.writeByte(i15);
            }
            list.add(byteBufBuffer);
            list.add(byteBufContent2.retain());
        } catch (Throwable th2) {
            byteBufBuffer.release();
            throw th2;
        }
    }
}

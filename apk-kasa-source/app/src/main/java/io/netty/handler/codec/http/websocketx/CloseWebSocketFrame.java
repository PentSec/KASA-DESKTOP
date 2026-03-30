package io.netty.handler.codec.http.websocketx;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import io.netty.util.CharsetUtil;

/* JADX INFO: loaded from: classes7.dex */
public class CloseWebSocketFrame extends WebSocketFrame {
    public CloseWebSocketFrame() {
        super(Unpooled.buffer(0));
    }

    private static ByteBuf newBinaryData(int i11, String str) {
        if (str == null) {
            str = "";
        }
        ByteBuf byteBufBuffer = Unpooled.buffer(str.length() + 2);
        byteBufBuffer.writeShort(i11);
        if (!str.isEmpty()) {
            byteBufBuffer.writeCharSequence(str, CharsetUtil.UTF_8);
        }
        byteBufBuffer.readerIndex(0);
        return byteBufBuffer;
    }

    public String reasonText() {
        ByteBuf byteBufContent = content();
        if (byteBufContent == null || byteBufContent.capacity() <= 2) {
            return "";
        }
        byteBufContent.readerIndex(2);
        String string = byteBufContent.toString(CharsetUtil.UTF_8);
        byteBufContent.readerIndex(0);
        return string;
    }

    public int statusCode() {
        ByteBuf byteBufContent = content();
        if (byteBufContent == null || byteBufContent.capacity() == 0) {
            return -1;
        }
        byteBufContent.readerIndex(0);
        return byteBufContent.getShort(0);
    }

    public CloseWebSocketFrame(WebSocketCloseStatus webSocketCloseStatus) {
        this(webSocketCloseStatus.code(), webSocketCloseStatus.reasonText());
    }

    public CloseWebSocketFrame(WebSocketCloseStatus webSocketCloseStatus, String str) {
        this(webSocketCloseStatus.code(), str);
    }

    @Override // io.netty.handler.codec.http.websocketx.WebSocketFrame, io.netty.buffer.DefaultByteBufHolder, io.netty.buffer.ByteBufHolder
    public CloseWebSocketFrame copy() {
        return (CloseWebSocketFrame) super.copy();
    }

    @Override // io.netty.handler.codec.http.websocketx.WebSocketFrame, io.netty.buffer.DefaultByteBufHolder, io.netty.buffer.ByteBufHolder
    public CloseWebSocketFrame duplicate() {
        return (CloseWebSocketFrame) super.duplicate();
    }

    @Override // io.netty.handler.codec.http.websocketx.WebSocketFrame, io.netty.buffer.DefaultByteBufHolder, io.netty.buffer.ByteBufHolder
    public CloseWebSocketFrame replace(ByteBuf byteBuf) {
        return new CloseWebSocketFrame(isFinalFragment(), rsv(), byteBuf);
    }

    @Override // io.netty.handler.codec.http.websocketx.WebSocketFrame, io.netty.buffer.DefaultByteBufHolder, io.netty.buffer.ByteBufHolder
    public CloseWebSocketFrame retainedDuplicate() {
        return (CloseWebSocketFrame) super.retainedDuplicate();
    }

    public CloseWebSocketFrame(int i11, String str) {
        this(true, 0, i11, str);
    }

    public CloseWebSocketFrame(boolean z11, int i11) {
        this(z11, i11, Unpooled.buffer(0));
    }

    public CloseWebSocketFrame(boolean z11, int i11, int i12, String str) {
        super(z11, i11, newBinaryData(i12, str));
    }

    public CloseWebSocketFrame(boolean z11, int i11, ByteBuf byteBuf) {
        super(z11, i11, byteBuf);
    }

    @Override // io.netty.handler.codec.http.websocketx.WebSocketFrame, io.netty.buffer.DefaultByteBufHolder, io.netty.util.ReferenceCounted
    public CloseWebSocketFrame retain() {
        super.retain();
        return this;
    }

    @Override // io.netty.handler.codec.http.websocketx.WebSocketFrame, io.netty.buffer.DefaultByteBufHolder, io.netty.util.ReferenceCounted
    public CloseWebSocketFrame touch() {
        super.touch();
        return this;
    }

    @Override // io.netty.handler.codec.http.websocketx.WebSocketFrame, io.netty.buffer.DefaultByteBufHolder, io.netty.util.ReferenceCounted
    public CloseWebSocketFrame retain(int i11) {
        super.retain(i11);
        return this;
    }

    @Override // io.netty.handler.codec.http.websocketx.WebSocketFrame, io.netty.buffer.DefaultByteBufHolder, io.netty.util.ReferenceCounted
    public CloseWebSocketFrame touch(Object obj) {
        super.touch(obj);
        return this;
    }
}

package io.netty.handler.codec.http.websocketx;

import androidx.databinding.library.baseAdapters.BR;
import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.MessageToMessageEncoder;
import io.netty.handler.codec.TooLongFrameException;
import io.netty.handler.codec.dns.DnsRecord;
import io.netty.handler.codec.memcache.binary.DefaultBinaryMemcacheRequest;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class WebSocket08FrameEncoder extends MessageToMessageEncoder<WebSocketFrame> implements b {
    private static final int GATHERING_WRITE_THRESHOLD = 1024;
    private static final byte OPCODE_BINARY = 2;
    private static final byte OPCODE_CLOSE = 8;
    private static final byte OPCODE_CONT = 0;
    private static final byte OPCODE_PING = 9;
    private static final byte OPCODE_PONG = 10;
    private static final byte OPCODE_TEXT = 1;
    private static final InternalLogger logger = InternalLoggerFactory.getInstance((Class<?>) WebSocket08FrameEncoder.class);
    private final boolean maskPayload;

    public WebSocket08FrameEncoder(boolean z11) {
        this.maskPayload = z11;
    }

    @Override // io.netty.handler.codec.MessageToMessageEncoder
    protected /* bridge */ /* synthetic */ void encode(ChannelHandlerContext channelHandlerContext, WebSocketFrame webSocketFrame, List list) throws Exception {
        encode2(channelHandlerContext, webSocketFrame, (List<Object>) list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v14, types: [io.netty.util.ReferenceCounted] */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX INFO: renamed from: encode, reason: avoid collision after fix types in other method */
    protected void encode2(ChannelHandlerContext channelHandlerContext, WebSocketFrame webSocketFrame, List<Object> list) throws Exception {
        byte b11;
        ?? r42;
        ByteBuf byteBufBuffer;
        ByteBuf byteBufContent = webSocketFrame.content();
        int i11 = 0;
        if (webSocketFrame instanceof TextWebSocketFrame) {
            b11 = 1;
        } else if (webSocketFrame instanceof PingWebSocketFrame) {
            b11 = 9;
        } else if (webSocketFrame instanceof PongWebSocketFrame) {
            b11 = 10;
        } else if (webSocketFrame instanceof CloseWebSocketFrame) {
            b11 = 8;
        } else if (webSocketFrame instanceof BinaryWebSocketFrame) {
            b11 = 2;
        } else {
            if (!(webSocketFrame instanceof ContinuationWebSocketFrame)) {
                throw new UnsupportedOperationException("Cannot encode frame of type: " + webSocketFrame.getClass().getName());
            }
            b11 = 0;
        }
        int i12 = byteBufContent.readableBytes();
        InternalLogger internalLogger = logger;
        if (internalLogger.isTraceEnabled()) {
            internalLogger.trace("Encoding WebSocket Frame opCode={} length={}", Byte.valueOf(b11), Integer.valueOf(i12));
        }
        int iRsv = ((webSocketFrame.rsv() % 8) << 4) | (webSocketFrame.isFinalFragment() ? 128 : 0) | (b11 % DefaultBinaryMemcacheRequest.REQUEST_MAGIC_BYTE);
        if (b11 == 9 && i12 > 125) {
            throw new TooLongFrameException("invalid payload for PING (payload length must be <= 125, was " + i12);
        }
        try {
            boolean z11 = this.maskPayload;
            int i13 = z11 ? 4 : 0;
            r42 = 1024;
            try {
                if (i12 <= 125) {
                    int i14 = i13 + 2;
                    if (z11 || i12 <= 1024) {
                        i14 += i12;
                    }
                    byteBufBuffer = channelHandlerContext.alloc().buffer(i14);
                    byteBufBuffer.writeByte(iRsv);
                    byteBufBuffer.writeByte((byte) (this.maskPayload ? ((byte) i12) | DefaultBinaryMemcacheRequest.REQUEST_MAGIC_BYTE : (byte) i12));
                } else if (i12 <= 65535) {
                    int i15 = i13 + 4;
                    if (z11 || i12 <= 1024) {
                        i15 += i12;
                    }
                    byteBufBuffer = channelHandlerContext.alloc().buffer(i15);
                    byteBufBuffer.writeByte(iRsv);
                    byteBufBuffer.writeByte(this.maskPayload ? DnsRecord.CLASS_NONE : BR.liveTagLiveData);
                    byteBufBuffer.writeByte((i12 >>> 8) & 255);
                    byteBufBuffer.writeByte(i12 & 255);
                } else {
                    int i16 = i13 + 10;
                    if (z11 || i12 <= 1024) {
                        i16 += i12;
                    }
                    byteBufBuffer = channelHandlerContext.alloc().buffer(i16);
                    byteBufBuffer.writeByte(iRsv);
                    byteBufBuffer.writeByte(this.maskPayload ? 255 : BR.liveTagVisible);
                    byteBufBuffer.writeLong(i12);
                }
                if (!this.maskPayload) {
                    if (byteBufBuffer.writableBytes() >= byteBufContent.readableBytes()) {
                        byteBufBuffer.writeBytes(byteBufContent);
                        list.add(byteBufBuffer);
                        return;
                    } else {
                        list.add(byteBufBuffer);
                        list.add(byteBufContent.retain());
                        return;
                    }
                }
                byte[] bArrArray = ByteBuffer.allocate(4).putInt((int) (Math.random() * 2.147483647E9d)).array();
                byteBufBuffer.writeBytes(bArrArray);
                ByteOrder byteOrderOrder = byteBufContent.order();
                ByteOrder byteOrderOrder2 = byteBufBuffer.order();
                int i17 = byteBufContent.readerIndex();
                int iWriterIndex = byteBufContent.writerIndex();
                if (byteOrderOrder == byteOrderOrder2) {
                    int iReverseBytes = ((bArrArray[0] & 255) << 24) | ((bArrArray[1] & 255) << 16) | ((bArrArray[2] & 255) << 8) | (bArrArray[3] & 255);
                    if (byteOrderOrder == ByteOrder.LITTLE_ENDIAN) {
                        iReverseBytes = Integer.reverseBytes(iReverseBytes);
                    }
                    while (i17 + 3 < iWriterIndex) {
                        byteBufBuffer.writeInt(byteBufContent.getInt(i17) ^ iReverseBytes);
                        i17 += 4;
                    }
                }
                while (i17 < iWriterIndex) {
                    byteBufBuffer.writeByte(byteBufContent.getByte(i17) ^ bArrArray[i11 % 4]);
                    i17++;
                    i11++;
                }
                list.add(byteBufBuffer);
            } catch (Throwable th2) {
                th = th2;
                if (r42 != 0) {
                    r42.release();
                }
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            r42 = 0;
        }
    }
}

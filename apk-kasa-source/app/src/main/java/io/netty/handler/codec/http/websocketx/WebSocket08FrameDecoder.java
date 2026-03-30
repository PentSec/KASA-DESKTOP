package io.netty.handler.codec.http.websocketx;

import android.support.v4.media.session.PlaybackStateCompat;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufUtil;
import io.netty.buffer.Unpooled;
import io.netty.channel.ChannelFutureListener;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.ByteToMessageDecoder;
import io.netty.handler.codec.TooLongFrameException;
import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import io.netty.handler.codec.memcache.binary.DefaultBinaryMemcacheRequest;
import io.netty.util.ReferenceCounted;
import io.netty.util.concurrent.Future;
import io.netty.util.concurrent.GenericFutureListener;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.nio.ByteOrder;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class WebSocket08FrameDecoder extends ByteToMessageDecoder implements a {
    private static final byte OPCODE_BINARY = 2;
    private static final byte OPCODE_CLOSE = 8;
    private static final byte OPCODE_CONT = 0;
    private static final byte OPCODE_PING = 9;
    private static final byte OPCODE_PONG = 10;
    private static final byte OPCODE_TEXT = 1;
    private static final InternalLogger logger = InternalLoggerFactory.getInstance((Class<?>) WebSocket08FrameDecoder.class);
    private final WebSocketDecoderConfig config;
    private int fragmentedFramesCount;
    private boolean frameFinalFlag;
    private boolean frameMasked;
    private int frameOpcode;
    private int framePayloadLen1;
    private long framePayloadLength;
    private int frameRsv;
    private byte[] maskingKey;
    private boolean receivedClosingHandshake;
    private State state;

    /* JADX INFO: renamed from: io.netty.handler.codec.http.websocketx.WebSocket08FrameDecoder$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$io$netty$handler$codec$http$websocketx$WebSocket08FrameDecoder$State;

        static {
            int[] iArr = new int[State.values().length];
            $SwitchMap$io$netty$handler$codec$http$websocketx$WebSocket08FrameDecoder$State = iArr;
            try {
                iArr[State.READING_FIRST.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$io$netty$handler$codec$http$websocketx$WebSocket08FrameDecoder$State[State.READING_SECOND.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$io$netty$handler$codec$http$websocketx$WebSocket08FrameDecoder$State[State.READING_SIZE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$io$netty$handler$codec$http$websocketx$WebSocket08FrameDecoder$State[State.MASKING_KEY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$io$netty$handler$codec$http$websocketx$WebSocket08FrameDecoder$State[State.PAYLOAD.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$io$netty$handler$codec$http$websocketx$WebSocket08FrameDecoder$State[State.CORRUPT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    enum State {
        READING_FIRST,
        READING_SECOND,
        READING_SIZE,
        MASKING_KEY,
        PAYLOAD,
        CORRUPT
    }

    public WebSocket08FrameDecoder(boolean z11, boolean z12, int i11) {
        this(z11, z12, i11, false);
    }

    private void protocolViolation(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf, String str) {
        protocolViolation(channelHandlerContext, byteBuf, WebSocketCloseStatus.PROTOCOL_ERROR, str);
    }

    private static int toFrameLength(long j11) {
        if (j11 <= 2147483647L) {
            return (int) j11;
        }
        throw new TooLongFrameException("Length:" + j11);
    }

    private void unmask(ByteBuf byteBuf) {
        int i11 = byteBuf.readerIndex();
        int iWriterIndex = byteBuf.writerIndex();
        ByteOrder byteOrderOrder = byteBuf.order();
        byte[] bArr = this.maskingKey;
        int iReverseBytes = (bArr[3] & 255) | ((bArr[0] & 255) << 24) | ((bArr[1] & 255) << 16) | ((bArr[2] & 255) << 8);
        if (byteOrderOrder == ByteOrder.LITTLE_ENDIAN) {
            iReverseBytes = Integer.reverseBytes(iReverseBytes);
        }
        while (i11 + 3 < iWriterIndex) {
            byteBuf.setInt(i11, byteBuf.getInt(i11) ^ iReverseBytes);
            i11 += 4;
        }
        while (i11 < iWriterIndex) {
            byteBuf.setByte(i11, byteBuf.getByte(i11) ^ this.maskingKey[i11 % 4]);
            i11++;
        }
    }

    protected void checkCloseFrameBody(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf) {
        if (byteBuf == null || !byteBuf.isReadable()) {
            return;
        }
        if (byteBuf.readableBytes() == 1) {
            protocolViolation(channelHandlerContext, byteBuf, WebSocketCloseStatus.INVALID_PAYLOAD_DATA, "Invalid close frame body");
        }
        int i11 = byteBuf.readerIndex();
        byteBuf.readerIndex(0);
        short s11 = byteBuf.readShort();
        if (!WebSocketCloseStatus.isValidStatusCode(s11)) {
            protocolViolation(channelHandlerContext, byteBuf, "Invalid close frame getStatus code: " + ((int) s11));
        }
        if (byteBuf.isReadable()) {
            try {
                new Utf8Validator().check(byteBuf);
            } catch (CorruptedWebSocketFrameException e11) {
                protocolViolation(channelHandlerContext, byteBuf, e11);
            }
        }
        byteBuf.readerIndex(i11);
    }

    @Override // io.netty.handler.codec.ByteToMessageDecoder
    protected void decode(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf, List<Object> list) throws Exception {
        int i11;
        if (this.receivedClosingHandshake) {
            byteBuf.skipBytes(actualReadableBytes());
            return;
        }
        switch (AnonymousClass1.$SwitchMap$io$netty$handler$codec$http$websocketx$WebSocket08FrameDecoder$State[this.state.ordinal()]) {
            case 1:
                if (byteBuf.isReadable()) {
                    this.framePayloadLength = 0L;
                    byte b11 = byteBuf.readByte();
                    this.frameFinalFlag = (b11 & DefaultBinaryMemcacheRequest.REQUEST_MAGIC_BYTE) != 0;
                    this.frameRsv = (b11 & 112) >> 4;
                    this.frameOpcode = b11 & BinaryMemcacheOpcodes.PREPEND;
                    InternalLogger internalLogger = logger;
                    if (internalLogger.isTraceEnabled()) {
                        internalLogger.trace("Decoding WebSocket Frame opCode={}", Integer.valueOf(this.frameOpcode));
                    }
                    this.state = State.READING_SECOND;
                    break;
                } else {
                    return;
                }
            case 2:
                if (byteBuf.isReadable()) {
                    byte b12 = byteBuf.readByte();
                    this.frameMasked = (b12 & DefaultBinaryMemcacheRequest.REQUEST_MAGIC_BYTE) != 0;
                    this.framePayloadLen1 = b12 & 127;
                    if (this.frameRsv != 0 && !this.config.allowExtensions()) {
                        protocolViolation(channelHandlerContext, byteBuf, "RSV != 0 and no extension negotiated, RSV:" + this.frameRsv);
                        return;
                    }
                    if (!this.config.allowMaskMismatch() && this.config.expectMaskedFrames() != this.frameMasked) {
                        protocolViolation(channelHandlerContext, byteBuf, "received a frame that is not masked as expected");
                        return;
                    }
                    int i12 = this.frameOpcode;
                    if (i12 > 7) {
                        if (!this.frameFinalFlag) {
                            protocolViolation(channelHandlerContext, byteBuf, "fragmented control frame");
                            return;
                        }
                        int i13 = this.framePayloadLen1;
                        if (i13 > 125) {
                            protocolViolation(channelHandlerContext, byteBuf, "control frame with payload length > 125 octets");
                            return;
                        }
                        if (i12 != 8 && i12 != 9 && i12 != 10) {
                            protocolViolation(channelHandlerContext, byteBuf, "control frame using reserved opcode " + this.frameOpcode);
                            return;
                        }
                        if (i12 == 8 && i13 == 1) {
                            protocolViolation(channelHandlerContext, byteBuf, "received close control frame with payload len 1");
                            return;
                        }
                    } else {
                        if (i12 != 0 && i12 != 1 && i12 != 2) {
                            protocolViolation(channelHandlerContext, byteBuf, "data frame using reserved opcode " + this.frameOpcode);
                            return;
                        }
                        int i14 = this.fragmentedFramesCount;
                        if (i14 == 0 && i12 == 0) {
                            protocolViolation(channelHandlerContext, byteBuf, "received continuation data frame outside fragmented message");
                            return;
                        } else if (i14 != 0 && i12 != 0 && i12 != 9) {
                            protocolViolation(channelHandlerContext, byteBuf, "received non-continuation data frame while inside fragmented message");
                            return;
                        }
                    }
                    this.state = State.READING_SIZE;
                    break;
                } else {
                    return;
                }
            case 3:
                int i15 = this.framePayloadLen1;
                if (i15 == 126) {
                    if (byteBuf.readableBytes() < 2) {
                        return;
                    }
                    long unsignedShort = byteBuf.readUnsignedShort();
                    this.framePayloadLength = unsignedShort;
                    if (unsignedShort < 126) {
                        protocolViolation(channelHandlerContext, byteBuf, "invalid data frame length (not using minimal length encoding)");
                        return;
                    }
                } else if (i15 != 127) {
                    this.framePayloadLength = i15;
                } else {
                    if (byteBuf.readableBytes() < 8) {
                        return;
                    }
                    long j11 = byteBuf.readLong();
                    this.framePayloadLength = j11;
                    if (j11 < PlaybackStateCompat.ACTION_PREPARE_FROM_SEARCH) {
                        protocolViolation(channelHandlerContext, byteBuf, "invalid data frame length (not using minimal length encoding)");
                        return;
                    }
                }
                if (this.framePayloadLength <= this.config.maxFramePayloadLength()) {
                    InternalLogger internalLogger2 = logger;
                    if (internalLogger2.isTraceEnabled()) {
                        internalLogger2.trace("Decoding WebSocket Frame length={}", Long.valueOf(this.framePayloadLength));
                    }
                    this.state = State.MASKING_KEY;
                    break;
                } else {
                    protocolViolation(channelHandlerContext, byteBuf, WebSocketCloseStatus.MESSAGE_TOO_BIG, "Max frame length of " + this.config.maxFramePayloadLength() + " has been exceeded.");
                    return;
                }
            case 4:
                if (this.frameMasked) {
                    if (byteBuf.readableBytes() < 4) {
                        return;
                    }
                    if (this.maskingKey == null) {
                        this.maskingKey = new byte[4];
                    }
                    byteBuf.readBytes(this.maskingKey);
                }
                this.state = State.PAYLOAD;
            case 5:
                if (byteBuf.readableBytes() < this.framePayloadLength) {
                    return;
                }
                ReferenceCounted referenceCounted = null;
                try {
                    ByteBuf bytes = ByteBufUtil.readBytes(channelHandlerContext.alloc(), byteBuf, toFrameLength(this.framePayloadLength));
                    this.state = State.READING_FIRST;
                    if (this.frameMasked) {
                        unmask(bytes);
                    }
                    int i16 = this.frameOpcode;
                    if (i16 == 9) {
                        list.add(new PingWebSocketFrame(this.frameFinalFlag, this.frameRsv, bytes));
                        return;
                    }
                    if (i16 == 10) {
                        list.add(new PongWebSocketFrame(this.frameFinalFlag, this.frameRsv, bytes));
                        return;
                    }
                    if (i16 == 8) {
                        this.receivedClosingHandshake = true;
                        checkCloseFrameBody(channelHandlerContext, bytes);
                        list.add(new CloseWebSocketFrame(this.frameFinalFlag, this.frameRsv, bytes));
                        return;
                    }
                    boolean z11 = this.frameFinalFlag;
                    if (z11) {
                        if (i16 != 9) {
                            this.fragmentedFramesCount = 0;
                        }
                        i11 = 1;
                    } else {
                        i11 = 1;
                        this.fragmentedFramesCount++;
                    }
                    if (i16 == i11) {
                        list.add(new TextWebSocketFrame(z11, this.frameRsv, bytes));
                        return;
                    }
                    if (i16 == 2) {
                        list.add(new BinaryWebSocketFrame(z11, this.frameRsv, bytes));
                        return;
                    } else {
                        if (i16 == 0) {
                            list.add(new ContinuationWebSocketFrame(z11, this.frameRsv, bytes));
                            return;
                        }
                        throw new UnsupportedOperationException("Cannot decode web socket frame with opcode: " + this.frameOpcode);
                    }
                } catch (Throwable th2) {
                    if (0 != 0) {
                        referenceCounted.release();
                    }
                    throw th2;
                }
            case 6:
                if (byteBuf.isReadable()) {
                    byteBuf.readByte();
                    return;
                }
                return;
            default:
                throw new Error("Shouldn't reach here.");
        }
    }

    public WebSocket08FrameDecoder(boolean z11, boolean z12, int i11, boolean z13) {
        this(WebSocketDecoderConfig.newBuilder().expectMaskedFrames(z11).allowExtensions(z12).maxFramePayloadLength(i11).allowMaskMismatch(z13).build());
    }

    private void protocolViolation(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf, WebSocketCloseStatus webSocketCloseStatus, String str) {
        protocolViolation(channelHandlerContext, byteBuf, new CorruptedWebSocketFrameException(webSocketCloseStatus, str));
    }

    private void protocolViolation(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf, CorruptedWebSocketFrameException corruptedWebSocketFrameException) {
        Object closeWebSocketFrame;
        this.state = State.CORRUPT;
        int i11 = byteBuf.readableBytes();
        if (i11 > 0) {
            byteBuf.skipBytes(i11);
        }
        if (channelHandlerContext.channel().isActive() && this.config.closeOnProtocolViolation()) {
            if (!this.receivedClosingHandshake) {
                WebSocketCloseStatus webSocketCloseStatusCloseStatus = corruptedWebSocketFrameException.closeStatus();
                String message = corruptedWebSocketFrameException.getMessage();
                if (message == null) {
                    message = webSocketCloseStatusCloseStatus.reasonText();
                }
                closeWebSocketFrame = new CloseWebSocketFrame(webSocketCloseStatusCloseStatus, message);
            } else {
                closeWebSocketFrame = Unpooled.EMPTY_BUFFER;
            }
            channelHandlerContext.writeAndFlush(closeWebSocketFrame).addListener((GenericFutureListener<? extends Future<? super Void>>) ChannelFutureListener.CLOSE);
            throw corruptedWebSocketFrameException;
        }
        throw corruptedWebSocketFrameException;
    }

    public WebSocket08FrameDecoder(WebSocketDecoderConfig webSocketDecoderConfig) {
        this.state = State.READING_FIRST;
        this.config = (WebSocketDecoderConfig) ObjectUtil.checkNotNull(webSocketDecoderConfig, "decoderConfig");
    }
}

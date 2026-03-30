package io.netty.handler.codec.haproxy;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.ByteToMessageDecoder;
import io.netty.handler.codec.ProtocolDetectionResult;
import io.netty.util.CharsetUtil;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class HAProxyMessageDecoder extends ByteToMessageDecoder {
    private static final int BINARY_PREFIX_LENGTH = HAProxyConstants.BINARY_PREFIX.length;
    private static final ProtocolDetectionResult<HAProxyProtocolVersion> DETECTION_RESULT_V1 = ProtocolDetectionResult.detected(HAProxyProtocolVersion.V1);
    private static final ProtocolDetectionResult<HAProxyProtocolVersion> DETECTION_RESULT_V2 = ProtocolDetectionResult.detected(HAProxyProtocolVersion.V2);
    private static final int V1_MAX_LENGTH = 108;
    private static final int V2_MAX_LENGTH = 65551;
    private static final int V2_MAX_TLV = 65319;
    private static final int V2_MIN_LENGTH = 232;
    private int discardedBytes;
    private boolean discarding;
    private final boolean failFast;
    private boolean finished;
    private HeaderExtractor headerExtractor;
    private final int v2MaxHeaderSize;
    private int version;

    private abstract class HeaderExtractor {
        private final int maxHeaderSize;

        protected HeaderExtractor(int i11) {
            this.maxHeaderSize = i11;
        }

        protected abstract int delimiterLength(ByteBuf byteBuf, int i11);

        public ByteBuf extract(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf) throws Exception {
            int iFindEndOfHeader = findEndOfHeader(byteBuf);
            if (HAProxyMessageDecoder.this.discarding) {
                if (iFindEndOfHeader >= 0) {
                    int i11 = (HAProxyMessageDecoder.this.discardedBytes + iFindEndOfHeader) - byteBuf.readerIndex();
                    byteBuf.readerIndex(iFindEndOfHeader + delimiterLength(byteBuf, iFindEndOfHeader));
                    HAProxyMessageDecoder.this.discardedBytes = 0;
                    HAProxyMessageDecoder.this.discarding = false;
                    if (!HAProxyMessageDecoder.this.failFast) {
                        HAProxyMessageDecoder.this.failOverLimit(channelHandlerContext, "over " + i11);
                    }
                } else {
                    HAProxyMessageDecoder.this.discardedBytes += byteBuf.readableBytes();
                    byteBuf.skipBytes(byteBuf.readableBytes());
                }
                return null;
            }
            if (iFindEndOfHeader >= 0) {
                int i12 = iFindEndOfHeader - byteBuf.readerIndex();
                if (i12 > this.maxHeaderSize) {
                    byteBuf.readerIndex(iFindEndOfHeader + delimiterLength(byteBuf, iFindEndOfHeader));
                    HAProxyMessageDecoder.this.failOverLimit(channelHandlerContext, i12);
                    return null;
                }
                ByteBuf slice = byteBuf.readSlice(i12);
                byteBuf.skipBytes(delimiterLength(byteBuf, iFindEndOfHeader));
                return slice;
            }
            int i13 = byteBuf.readableBytes();
            if (i13 > this.maxHeaderSize) {
                HAProxyMessageDecoder.this.discardedBytes = i13;
                byteBuf.skipBytes(i13);
                HAProxyMessageDecoder.this.discarding = true;
                if (HAProxyMessageDecoder.this.failFast) {
                    HAProxyMessageDecoder.this.failOverLimit(channelHandlerContext, "over " + HAProxyMessageDecoder.this.discardedBytes);
                }
            }
            return null;
        }

        protected abstract int findEndOfHeader(ByteBuf byteBuf);
    }

    private final class LineHeaderExtractor extends HeaderExtractor {
        LineHeaderExtractor(int i11) {
            super(i11);
        }

        @Override // io.netty.handler.codec.haproxy.HAProxyMessageDecoder.HeaderExtractor
        protected int delimiterLength(ByteBuf byteBuf, int i11) {
            return byteBuf.getByte(i11) == 13 ? 2 : 1;
        }

        @Override // io.netty.handler.codec.haproxy.HAProxyMessageDecoder.HeaderExtractor
        protected int findEndOfHeader(ByteBuf byteBuf) {
            return HAProxyMessageDecoder.findEndOfLine(byteBuf);
        }
    }

    private final class StructHeaderExtractor extends HeaderExtractor {
        StructHeaderExtractor(int i11) {
            super(i11);
        }

        @Override // io.netty.handler.codec.haproxy.HAProxyMessageDecoder.HeaderExtractor
        protected int delimiterLength(ByteBuf byteBuf, int i11) {
            return 0;
        }

        @Override // io.netty.handler.codec.haproxy.HAProxyMessageDecoder.HeaderExtractor
        protected int findEndOfHeader(ByteBuf byteBuf) {
            return HAProxyMessageDecoder.findEndOfHeader(byteBuf);
        }
    }

    public HAProxyMessageDecoder() {
        this(true);
    }

    private ByteBuf decodeLine(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf) throws Exception {
        if (this.headerExtractor == null) {
            this.headerExtractor = new LineHeaderExtractor(108);
        }
        return this.headerExtractor.extract(channelHandlerContext, byteBuf);
    }

    private ByteBuf decodeStruct(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf) throws Exception {
        if (this.headerExtractor == null) {
            this.headerExtractor = new StructHeaderExtractor(this.v2MaxHeaderSize);
        }
        return this.headerExtractor.extract(channelHandlerContext, byteBuf);
    }

    public static ProtocolDetectionResult<HAProxyProtocolVersion> detectProtocol(ByteBuf byteBuf) {
        if (byteBuf.readableBytes() < 12) {
            return ProtocolDetectionResult.needsMoreData();
        }
        int i11 = byteBuf.readerIndex();
        return match(HAProxyConstants.BINARY_PREFIX, byteBuf, i11) ? DETECTION_RESULT_V2 : match(HAProxyConstants.TEXT_PREFIX, byteBuf, i11) ? DETECTION_RESULT_V1 : ProtocolDetectionResult.invalid();
    }

    private void fail(ChannelHandlerContext channelHandlerContext, String str, Exception exc) {
        this.finished = true;
        channelHandlerContext.close();
        if (str != null && exc != null) {
            throw new HAProxyProtocolException(str, exc);
        }
        if (str != null) {
            throw new HAProxyProtocolException(str);
        }
        if (exc == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void failOverLimit(ChannelHandlerContext channelHandlerContext, int i11) {
        failOverLimit(channelHandlerContext, String.valueOf(i11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int findEndOfHeader(ByteBuf byteBuf) {
        int unsignedShort;
        int i11 = byteBuf.readableBytes();
        if (i11 >= 16 && i11 >= (unsignedShort = byteBuf.getUnsignedShort(byteBuf.readerIndex() + 14) + 16)) {
            return unsignedShort;
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int findEndOfLine(ByteBuf byteBuf) {
        int iWriterIndex = byteBuf.writerIndex();
        for (int i11 = byteBuf.readerIndex(); i11 < iWriterIndex; i11++) {
            if (byteBuf.getByte(i11) == 13 && i11 < iWriterIndex - 1 && byteBuf.getByte(i11 + 1) == 10) {
                return i11;
            }
        }
        return -1;
    }

    private static int findVersion(ByteBuf byteBuf) {
        if (byteBuf.readableBytes() < 13) {
            return -1;
        }
        int i11 = byteBuf.readerIndex();
        if (match(HAProxyConstants.BINARY_PREFIX, byteBuf, i11)) {
            return byteBuf.getByte(i11 + BINARY_PREFIX_LENGTH);
        }
        return 1;
    }

    private static boolean match(byte[] bArr, ByteBuf byteBuf, int i11) {
        for (int i12 = 0; i12 < bArr.length; i12++) {
            if (byteBuf.getByte(i11 + i12) != bArr[i12]) {
                return false;
            }
        }
        return true;
    }

    @Override // io.netty.handler.codec.ByteToMessageDecoder, io.netty.channel.ChannelInboundHandlerAdapter, io.netty.channel.ChannelInboundHandler
    public void channelRead(ChannelHandlerContext channelHandlerContext, Object obj) throws Exception {
        super.channelRead(channelHandlerContext, obj);
        if (this.finished) {
            channelHandlerContext.pipeline().remove(this);
        }
    }

    @Override // io.netty.handler.codec.ByteToMessageDecoder
    protected final void decode(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf, List<Object> list) throws Exception {
        if (this.version == -1) {
            int iFindVersion = findVersion(byteBuf);
            this.version = iFindVersion;
            if (iFindVersion == -1) {
                return;
            }
        }
        ByteBuf byteBufDecodeLine = this.version == 1 ? decodeLine(channelHandlerContext, byteBuf) : decodeStruct(channelHandlerContext, byteBuf);
        if (byteBufDecodeLine != null) {
            this.finished = true;
            try {
                if (this.version == 1) {
                    list.add(HAProxyMessage.decodeHeader(byteBufDecodeLine.toString(CharsetUtil.US_ASCII)));
                } else {
                    list.add(HAProxyMessage.decodeHeader(byteBufDecodeLine));
                }
            } catch (HAProxyProtocolException e11) {
                fail(channelHandlerContext, null, e11);
            }
        }
    }

    @Override // io.netty.handler.codec.ByteToMessageDecoder
    public boolean isSingleDecode() {
        return true;
    }

    public HAProxyMessageDecoder(boolean z11) {
        this.version = -1;
        this.v2MaxHeaderSize = V2_MAX_LENGTH;
        this.failFast = z11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void failOverLimit(ChannelHandlerContext channelHandlerContext, String str) {
        fail(channelHandlerContext, "header length (" + str + ") exceeds the allowed maximum (" + (this.version == 1 ? 108 : this.v2MaxHeaderSize) + ')', null);
    }

    public HAProxyMessageDecoder(int i11) {
        this(i11, true);
    }

    public HAProxyMessageDecoder(int i11, boolean z11) {
        int i12;
        this.version = -1;
        if (i11 < 1) {
            this.v2MaxHeaderSize = V2_MIN_LENGTH;
        } else if (i11 > V2_MAX_TLV || (i12 = i11 + V2_MIN_LENGTH) > V2_MAX_LENGTH) {
            this.v2MaxHeaderSize = V2_MAX_LENGTH;
        } else {
            this.v2MaxHeaderSize = i12;
        }
        this.failFast = z11;
    }
}

package io.netty.handler.codec;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.util.ByteProcessor;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class LineBasedFrameDecoder extends ByteToMessageDecoder {
    private int discardedBytes;
    private boolean discarding;
    private final boolean failFast;
    private final int maxLength;
    private int offset;
    private final boolean stripDelimiter;

    public LineBasedFrameDecoder(int i11) {
        this(i11, true, false);
    }

    private void fail(ChannelHandlerContext channelHandlerContext, int i11) {
        fail(channelHandlerContext, String.valueOf(i11));
    }

    private int findEndOfLine(ByteBuf byteBuf) {
        int i11 = byteBuf.readableBytes();
        int i12 = byteBuf.readerIndex();
        int i13 = this.offset;
        int iForEachByte = byteBuf.forEachByte(i12 + i13, i11 - i13, ByteProcessor.FIND_LF);
        if (iForEachByte >= 0) {
            this.offset = 0;
            return (iForEachByte <= 0 || byteBuf.getByte(iForEachByte + (-1)) != 13) ? iForEachByte : iForEachByte - 1;
        }
        this.offset = i11;
        return iForEachByte;
    }

    @Override // io.netty.handler.codec.ByteToMessageDecoder
    protected final void decode(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf, List<Object> list) throws Exception {
        Object objDecode = decode(channelHandlerContext, byteBuf);
        if (objDecode != null) {
            list.add(objDecode);
        }
    }

    public LineBasedFrameDecoder(int i11, boolean z11, boolean z12) {
        this.maxLength = i11;
        this.failFast = z12;
        this.stripDelimiter = z11;
    }

    private void fail(ChannelHandlerContext channelHandlerContext, String str) {
        channelHandlerContext.fireExceptionCaught((Throwable) new TooLongFrameException("frame length (" + str + ") exceeds the allowed maximum (" + this.maxLength + ')'));
    }

    protected Object decode(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf) throws Exception {
        int iFindEndOfLine = findEndOfLine(byteBuf);
        if (this.discarding) {
            if (iFindEndOfLine >= 0) {
                int i11 = (this.discardedBytes + iFindEndOfLine) - byteBuf.readerIndex();
                byteBuf.readerIndex(iFindEndOfLine + (byteBuf.getByte(iFindEndOfLine) != 13 ? 1 : 2));
                this.discardedBytes = 0;
                this.discarding = false;
                if (!this.failFast) {
                    fail(channelHandlerContext, i11);
                }
            } else {
                this.discardedBytes += byteBuf.readableBytes();
                byteBuf.readerIndex(byteBuf.writerIndex());
                this.offset = 0;
            }
            return null;
        }
        if (iFindEndOfLine >= 0) {
            int i12 = iFindEndOfLine - byteBuf.readerIndex();
            int i13 = byteBuf.getByte(iFindEndOfLine) != 13 ? 1 : 2;
            if (i12 > this.maxLength) {
                byteBuf.readerIndex(iFindEndOfLine + i13);
                fail(channelHandlerContext, i12);
                return null;
            }
            if (this.stripDelimiter) {
                ByteBuf retainedSlice = byteBuf.readRetainedSlice(i12);
                byteBuf.skipBytes(i13);
                return retainedSlice;
            }
            return byteBuf.readRetainedSlice(i12 + i13);
        }
        int i14 = byteBuf.readableBytes();
        if (i14 > this.maxLength) {
            this.discardedBytes = i14;
            byteBuf.readerIndex(byteBuf.writerIndex());
            this.discarding = true;
            this.offset = 0;
            if (this.failFast) {
                fail(channelHandlerContext, "over " + this.discardedBytes);
            }
        }
        return null;
    }
}

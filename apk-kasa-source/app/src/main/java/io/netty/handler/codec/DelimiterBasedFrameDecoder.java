package io.netty.handler.codec;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.util.internal.ObjectUtil;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class DelimiterBasedFrameDecoder extends ByteToMessageDecoder {
    private final ByteBuf[] delimiters;
    private boolean discardingTooLongFrame;
    private final boolean failFast;
    private final LineBasedFrameDecoder lineBasedDecoder;
    private final int maxFrameLength;
    private final boolean stripDelimiter;
    private int tooLongFrameLength;

    public DelimiterBasedFrameDecoder(int i11, ByteBuf byteBuf) {
        this(i11, true, byteBuf);
    }

    private void fail(long j11) {
        if (j11 <= 0) {
            throw new TooLongFrameException("frame length exceeds " + this.maxFrameLength + " - discarding");
        }
        throw new TooLongFrameException("frame length exceeds " + this.maxFrameLength + ": " + j11 + " - discarded");
    }

    private static int indexOf(ByteBuf byteBuf, ByteBuf byteBuf2) {
        for (int i11 = byteBuf.readerIndex(); i11 < byteBuf.writerIndex(); i11++) {
            int i12 = 0;
            int i13 = i11;
            while (i12 < byteBuf2.capacity() && byteBuf.getByte(i13) == byteBuf2.getByte(i12)) {
                i13++;
                if (i13 == byteBuf.writerIndex() && i12 != byteBuf2.capacity() - 1) {
                    return -1;
                }
                i12++;
            }
            if (i12 == byteBuf2.capacity()) {
                return i11 - byteBuf.readerIndex();
            }
        }
        return -1;
    }

    private static boolean isLineBased(ByteBuf[] byteBufArr) {
        if (byteBufArr.length != 2) {
            return false;
        }
        ByteBuf byteBuf = byteBufArr[0];
        ByteBuf byteBuf2 = byteBufArr[1];
        if (byteBuf.capacity() < byteBuf2.capacity()) {
            byteBuf = byteBufArr[1];
            byteBuf2 = byteBufArr[0];
        }
        return byteBuf.capacity() == 2 && byteBuf2.capacity() == 1 && byteBuf.getByte(0) == 13 && byteBuf.getByte(1) == 10 && byteBuf2.getByte(0) == 10;
    }

    private boolean isSubclass() {
        return getClass() != DelimiterBasedFrameDecoder.class;
    }

    private static void validateDelimiter(ByteBuf byteBuf) {
        ObjectUtil.checkNotNull(byteBuf, "delimiter");
        if (!byteBuf.isReadable()) {
            throw new IllegalArgumentException("empty delimiter");
        }
    }

    private static void validateMaxFrameLength(int i11) {
        ObjectUtil.checkPositive(i11, "maxFrameLength");
    }

    @Override // io.netty.handler.codec.ByteToMessageDecoder
    protected final void decode(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf, List<Object> list) throws Exception {
        Object objDecode = decode(channelHandlerContext, byteBuf);
        if (objDecode != null) {
            list.add(objDecode);
        }
    }

    public DelimiterBasedFrameDecoder(int i11, boolean z11, ByteBuf byteBuf) {
        this(i11, z11, true, byteBuf);
    }

    public DelimiterBasedFrameDecoder(int i11, boolean z11, boolean z12, ByteBuf byteBuf) {
        this(i11, z11, z12, byteBuf.slice(byteBuf.readerIndex(), byteBuf.readableBytes()));
    }

    protected Object decode(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf) throws Exception {
        LineBasedFrameDecoder lineBasedFrameDecoder = this.lineBasedDecoder;
        if (lineBasedFrameDecoder != null) {
            return lineBasedFrameDecoder.decode(channelHandlerContext, byteBuf);
        }
        int i11 = Integer.MAX_VALUE;
        ByteBuf byteBuf2 = null;
        for (ByteBuf byteBuf3 : this.delimiters) {
            int iIndexOf = indexOf(byteBuf, byteBuf3);
            if (iIndexOf >= 0 && iIndexOf < i11) {
                byteBuf2 = byteBuf3;
                i11 = iIndexOf;
            }
        }
        if (byteBuf2 != null) {
            int iCapacity = byteBuf2.capacity();
            if (this.discardingTooLongFrame) {
                this.discardingTooLongFrame = false;
                byteBuf.skipBytes(i11 + iCapacity);
                int i12 = this.tooLongFrameLength;
                this.tooLongFrameLength = 0;
                if (!this.failFast) {
                    fail(i12);
                }
                return null;
            }
            if (i11 > this.maxFrameLength) {
                byteBuf.skipBytes(iCapacity + i11);
                fail(i11);
                return null;
            }
            if (this.stripDelimiter) {
                ByteBuf retainedSlice = byteBuf.readRetainedSlice(i11);
                byteBuf.skipBytes(iCapacity);
                return retainedSlice;
            }
            return byteBuf.readRetainedSlice(i11 + iCapacity);
        }
        if (!this.discardingTooLongFrame) {
            if (byteBuf.readableBytes() > this.maxFrameLength) {
                this.tooLongFrameLength = byteBuf.readableBytes();
                byteBuf.skipBytes(byteBuf.readableBytes());
                this.discardingTooLongFrame = true;
                if (this.failFast) {
                    fail(this.tooLongFrameLength);
                }
            }
        } else {
            this.tooLongFrameLength += byteBuf.readableBytes();
            byteBuf.skipBytes(byteBuf.readableBytes());
        }
        return null;
    }

    public DelimiterBasedFrameDecoder(int i11, ByteBuf... byteBufArr) {
        this(i11, true, byteBufArr);
    }

    public DelimiterBasedFrameDecoder(int i11, boolean z11, ByteBuf... byteBufArr) {
        this(i11, z11, true, byteBufArr);
    }

    public DelimiterBasedFrameDecoder(int i11, boolean z11, boolean z12, ByteBuf... byteBufArr) {
        validateMaxFrameLength(i11);
        ObjectUtil.checkNonEmpty(byteBufArr, "delimiters");
        if (isLineBased(byteBufArr) && !isSubclass()) {
            this.lineBasedDecoder = new LineBasedFrameDecoder(i11, z11, z12);
            this.delimiters = null;
        } else {
            this.delimiters = new ByteBuf[byteBufArr.length];
            for (int i12 = 0; i12 < byteBufArr.length; i12++) {
                ByteBuf byteBuf = byteBufArr[i12];
                validateDelimiter(byteBuf);
                this.delimiters[i12] = byteBuf.slice(byteBuf.readerIndex(), byteBuf.readableBytes());
            }
            this.lineBasedDecoder = null;
        }
        this.maxFrameLength = i11;
        this.stripDelimiter = z11;
        this.failFast = z12;
    }
}

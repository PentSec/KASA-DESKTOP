package io.netty.handler.codec.xml;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.ByteToMessageDecoder;
import io.netty.handler.codec.CorruptedFrameException;
import io.netty.handler.codec.TooLongFrameException;

/* JADX INFO: loaded from: classes7.dex */
public class XmlFrameDecoder extends ByteToMessageDecoder {
    private final int maxFrameLength;

    public XmlFrameDecoder(int i11) {
        if (i11 < 1) {
            throw new IllegalArgumentException("maxFrameLength must be a positive int");
        }
        this.maxFrameLength = i11;
    }

    private static ByteBuf extractFrame(ByteBuf byteBuf, int i11, int i12) {
        return byteBuf.copy(i11, i12);
    }

    private void fail(long j11) {
        if (j11 <= 0) {
            throw new TooLongFrameException("frame length exceeds " + this.maxFrameLength + " - discarding");
        }
        throw new TooLongFrameException("frame length exceeds " + this.maxFrameLength + ": " + j11 + " - discarded");
    }

    private static boolean isCDATABlockStart(ByteBuf byteBuf, int i11) {
        return i11 < byteBuf.writerIndex() + (-8) && byteBuf.getByte(i11 + 2) == 91 && byteBuf.getByte(i11 + 3) == 67 && byteBuf.getByte(i11 + 4) == 68 && byteBuf.getByte(i11 + 5) == 65 && byteBuf.getByte(i11 + 6) == 84 && byteBuf.getByte(i11 + 7) == 65 && byteBuf.getByte(i11 + 8) == 91;
    }

    private static boolean isCommentBlockStart(ByteBuf byteBuf, int i11) {
        return i11 < byteBuf.writerIndex() + (-3) && byteBuf.getByte(i11 + 2) == 45 && byteBuf.getByte(i11 + 3) == 45;
    }

    private static boolean isValidStartCharForXmlElement(byte b11) {
        return (b11 >= 97 && b11 <= 122) || (b11 >= 65 && b11 <= 90) || b11 == 58 || b11 == 95;
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0090  */
    @Override // io.netty.handler.codec.ByteToMessageDecoder
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void decode(io.netty.channel.ChannelHandlerContext r19, io.netty.buffer.ByteBuf r20, java.util.List<java.lang.Object> r21) throws java.lang.Exception {
        /*
            Method dump skipped, instruction units count: 269
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: io.netty.handler.codec.xml.XmlFrameDecoder.decode(io.netty.channel.ChannelHandlerContext, io.netty.buffer.ByteBuf, java.util.List):void");
    }

    private static void fail(ChannelHandlerContext channelHandlerContext) {
        channelHandlerContext.fireExceptionCaught((Throwable) new CorruptedFrameException("frame contains content before the xml starts"));
    }
}

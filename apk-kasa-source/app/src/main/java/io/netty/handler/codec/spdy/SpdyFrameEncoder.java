package io.netty.handler.codec.spdy;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufAllocator;
import io.netty.util.internal.ObjectUtil;
import java.nio.ByteOrder;
import java.util.Set;

/* JADX INFO: loaded from: classes7.dex */
public class SpdyFrameEncoder {
    private final int version;

    public SpdyFrameEncoder(SpdyVersion spdyVersion) {
        this.version = ((SpdyVersion) ObjectUtil.checkNotNull(spdyVersion, "spdyVersion")).getVersion();
    }

    private void writeControlFrameHeader(ByteBuf byteBuf, int i11, byte b11, int i12) {
        byteBuf.writeShort(this.version | 32768);
        byteBuf.writeShort(i11);
        byteBuf.writeByte(b11);
        byteBuf.writeMedium(i12);
    }

    public ByteBuf encodeDataFrame(ByteBufAllocator byteBufAllocator, int i11, boolean z11, ByteBuf byteBuf) {
        int i12 = byteBuf.readableBytes();
        ByteBuf byteBufOrder = byteBufAllocator.ioBuffer(i12 + 8).order(ByteOrder.BIG_ENDIAN);
        byteBufOrder.writeInt(i11 & Integer.MAX_VALUE);
        byteBufOrder.writeByte(z11 ? 1 : 0);
        byteBufOrder.writeMedium(i12);
        byteBufOrder.writeBytes(byteBuf, byteBuf.readerIndex(), i12);
        return byteBufOrder;
    }

    public ByteBuf encodeGoAwayFrame(ByteBufAllocator byteBufAllocator, int i11, int i12) {
        ByteBuf byteBufOrder = byteBufAllocator.ioBuffer(16).order(ByteOrder.BIG_ENDIAN);
        writeControlFrameHeader(byteBufOrder, 7, (byte) 0, 8);
        byteBufOrder.writeInt(i11);
        byteBufOrder.writeInt(i12);
        return byteBufOrder;
    }

    public ByteBuf encodeHeadersFrame(ByteBufAllocator byteBufAllocator, int i11, boolean z11, ByteBuf byteBuf) {
        int i12 = byteBuf.readableBytes();
        int i13 = i12 + 4;
        ByteBuf byteBufOrder = byteBufAllocator.ioBuffer(i13 + 8).order(ByteOrder.BIG_ENDIAN);
        writeControlFrameHeader(byteBufOrder, 8, z11 ? (byte) 1 : (byte) 0, i13);
        byteBufOrder.writeInt(i11);
        byteBufOrder.writeBytes(byteBuf, byteBuf.readerIndex(), i12);
        return byteBufOrder;
    }

    public ByteBuf encodePingFrame(ByteBufAllocator byteBufAllocator, int i11) {
        ByteBuf byteBufOrder = byteBufAllocator.ioBuffer(12).order(ByteOrder.BIG_ENDIAN);
        writeControlFrameHeader(byteBufOrder, 6, (byte) 0, 4);
        byteBufOrder.writeInt(i11);
        return byteBufOrder;
    }

    public ByteBuf encodeRstStreamFrame(ByteBufAllocator byteBufAllocator, int i11, int i12) {
        ByteBuf byteBufOrder = byteBufAllocator.ioBuffer(16).order(ByteOrder.BIG_ENDIAN);
        writeControlFrameHeader(byteBufOrder, 3, (byte) 0, 8);
        byteBufOrder.writeInt(i11);
        byteBufOrder.writeInt(i12);
        return byteBufOrder;
    }

    public ByteBuf encodeSettingsFrame(ByteBufAllocator byteBufAllocator, SpdySettingsFrame spdySettingsFrame) {
        Set<Integer> setIds = spdySettingsFrame.ids();
        int size = setIds.size();
        boolean zClearPreviouslyPersistedSettings = spdySettingsFrame.clearPreviouslyPersistedSettings();
        int i11 = (size * 8) + 4;
        ByteBuf byteBufOrder = byteBufAllocator.ioBuffer(i11 + 8).order(ByteOrder.BIG_ENDIAN);
        writeControlFrameHeader(byteBufOrder, 4, zClearPreviouslyPersistedSettings ? (byte) 1 : (byte) 0, i11);
        byteBufOrder.writeInt(size);
        for (Integer num : setIds) {
            byte b11 = spdySettingsFrame.isPersistValue(num.intValue()) ? (byte) 1 : (byte) 0;
            if (spdySettingsFrame.isPersisted(num.intValue())) {
                b11 = (byte) (b11 | 2);
            }
            byteBufOrder.writeByte(b11);
            byteBufOrder.writeMedium(num.intValue());
            byteBufOrder.writeInt(spdySettingsFrame.getValue(num.intValue()));
        }
        return byteBufOrder;
    }

    public ByteBuf encodeSynReplyFrame(ByteBufAllocator byteBufAllocator, int i11, boolean z11, ByteBuf byteBuf) {
        int i12 = byteBuf.readableBytes();
        int i13 = i12 + 4;
        ByteBuf byteBufOrder = byteBufAllocator.ioBuffer(i13 + 8).order(ByteOrder.BIG_ENDIAN);
        writeControlFrameHeader(byteBufOrder, 2, z11 ? (byte) 1 : (byte) 0, i13);
        byteBufOrder.writeInt(i11);
        byteBufOrder.writeBytes(byteBuf, byteBuf.readerIndex(), i12);
        return byteBufOrder;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ByteBuf encodeSynStreamFrame(ByteBufAllocator byteBufAllocator, int i11, int i12, byte b11, boolean z11, boolean z12, ByteBuf byteBuf) {
        int i13 = byteBuf.readableBytes();
        byte b12 = z11;
        if (z12) {
            b12 = (byte) (z11 | 2);
        }
        int i14 = i13 + 10;
        ByteBuf byteBufOrder = byteBufAllocator.ioBuffer(i14 + 8).order(ByteOrder.BIG_ENDIAN);
        writeControlFrameHeader(byteBufOrder, 1, b12, i14);
        byteBufOrder.writeInt(i11);
        byteBufOrder.writeInt(i12);
        byteBufOrder.writeShort((b11 & 255) << 13);
        byteBufOrder.writeBytes(byteBuf, byteBuf.readerIndex(), i13);
        return byteBufOrder;
    }

    public ByteBuf encodeWindowUpdateFrame(ByteBufAllocator byteBufAllocator, int i11, int i12) {
        ByteBuf byteBufOrder = byteBufAllocator.ioBuffer(16).order(ByteOrder.BIG_ENDIAN);
        writeControlFrameHeader(byteBufOrder, 9, (byte) 0, 8);
        byteBufOrder.writeInt(i11);
        byteBufOrder.writeInt(i12);
        return byteBufOrder;
    }
}

package io.netty.handler.codec.protobuf;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.ByteToMessageDecoder;
import io.netty.handler.codec.CorruptedFrameException;
import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class ProtobufVarint32FrameDecoder extends ByteToMessageDecoder {
    private static int readRawVarint32(ByteBuf byteBuf) {
        int i11;
        if (!byteBuf.isReadable()) {
            return 0;
        }
        byteBuf.markReaderIndex();
        byte b11 = byteBuf.readByte();
        if (b11 >= 0) {
            return b11;
        }
        int i12 = b11 & 127;
        if (!byteBuf.isReadable()) {
            byteBuf.resetReaderIndex();
            return 0;
        }
        byte b12 = byteBuf.readByte();
        if (b12 >= 0) {
            i11 = b12 << 7;
        } else {
            i12 |= (b12 & 127) << 7;
            if (!byteBuf.isReadable()) {
                byteBuf.resetReaderIndex();
                return 0;
            }
            byte b13 = byteBuf.readByte();
            if (b13 >= 0) {
                i11 = b13 << 14;
            } else {
                i12 |= (b13 & 127) << 14;
                if (!byteBuf.isReadable()) {
                    byteBuf.resetReaderIndex();
                    return 0;
                }
                byte b14 = byteBuf.readByte();
                if (b14 < 0) {
                    int i13 = i12 | ((b14 & 127) << 21);
                    if (!byteBuf.isReadable()) {
                        byteBuf.resetReaderIndex();
                        return 0;
                    }
                    byte b15 = byteBuf.readByte();
                    int i14 = i13 | (b15 << BinaryMemcacheOpcodes.TOUCH);
                    if (b15 >= 0) {
                        return i14;
                    }
                    throw new CorruptedFrameException("malformed varint.");
                }
                i11 = b14 << BinaryMemcacheOpcodes.INCREMENTQ;
            }
        }
        return i11 | i12;
    }

    @Override // io.netty.handler.codec.ByteToMessageDecoder
    protected void decode(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf, List<Object> list) throws Exception {
        byteBuf.markReaderIndex();
        int i11 = byteBuf.readerIndex();
        int rawVarint32 = readRawVarint32(byteBuf);
        if (i11 == byteBuf.readerIndex()) {
            return;
        }
        if (rawVarint32 < 0) {
            throw new CorruptedFrameException("negative length: " + rawVarint32);
        }
        if (byteBuf.readableBytes() < rawVarint32) {
            byteBuf.resetReaderIndex();
        } else {
            list.add(byteBuf.readRetainedSlice(rawVarint32));
        }
    }
}

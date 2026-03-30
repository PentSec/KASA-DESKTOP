package io.netty.handler.codec.protobuf;

import androidx.databinding.library.baseAdapters.BR;
import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.MessageToByteEncoder;

/* JADX INFO: loaded from: classes7.dex */
@ChannelHandler.a
public class ProtobufVarint32LengthFieldPrepender extends MessageToByteEncoder<ByteBuf> {
    static int computeRawVarint32Size(int i11) {
        if ((i11 & (-128)) == 0) {
            return 1;
        }
        if ((i11 & (-16384)) == 0) {
            return 2;
        }
        if (((-2097152) & i11) == 0) {
            return 3;
        }
        return (i11 & (-268435456)) == 0 ? 4 : 5;
    }

    static void writeRawVarint32(ByteBuf byteBuf, int i11) {
        while ((i11 & (-128)) != 0) {
            byteBuf.writeByte((i11 & BR.liveTagVisible) | 128);
            i11 >>>= 7;
        }
        byteBuf.writeByte(i11);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // io.netty.handler.codec.MessageToByteEncoder
    public void encode(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf, ByteBuf byteBuf2) throws Exception {
        int i11 = byteBuf.readableBytes();
        byteBuf2.ensureWritable(computeRawVarint32Size(i11) + i11);
        writeRawVarint32(byteBuf2, i11);
        byteBuf2.writeBytes(byteBuf, byteBuf.readerIndex(), i11);
    }
}

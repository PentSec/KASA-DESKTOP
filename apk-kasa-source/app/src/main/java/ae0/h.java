package ae0;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufAllocator;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.MessageToByteEncoder;

/* JADX INFO: compiled from: SSH2Encoder.java */
/* JADX INFO: loaded from: classes6.dex */
public class h extends MessageToByteEncoder<byte[]> {
    /* JADX INFO: Access modifiers changed from: protected */
    @Override // io.netty.handler.codec.MessageToByteEncoder
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void encode(ChannelHandlerContext channelHandlerContext, byte[] bArr, ByteBuf byteBuf) throws Exception {
        if (bArr == null) {
            return;
        }
        ByteBuf byteBufIoBuffer = ByteBufAllocator.DEFAULT.ioBuffer(bArr.length);
        byteBufIoBuffer.writeBytes(bArr);
        byteBuf.writeBytes(byteBufIoBuffer);
    }
}

package io.netty.handler.codec.marshalling;

import io.netty.buffer.ByteBuf;
import java.io.IOException;
import org.jboss.marshalling.ByteOutput;

/* JADX INFO: loaded from: classes7.dex */
class ChannelBufferByteOutput implements ByteOutput {
    private final ByteBuf buffer;

    ChannelBufferByteOutput(ByteBuf byteBuf) {
        this.buffer = byteBuf;
    }

    ByteBuf getBuffer() {
        return this.buffer;
    }

    public void write(int i11) throws IOException {
        this.buffer.writeByte(i11);
    }

    public void write(byte[] bArr) throws IOException {
        this.buffer.writeBytes(bArr);
    }

    public void write(byte[] bArr, int i11, int i12) throws IOException {
        this.buffer.writeBytes(bArr, i11, i12);
    }

    public void close() throws IOException {
    }

    public void flush() throws IOException {
    }
}

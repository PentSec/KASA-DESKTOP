package io.netty.buffer;

import io.netty.util.CharsetUtil;
import io.netty.util.internal.ObjectUtil;
import java.io.DataOutput;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes7.dex */
public class ByteBufOutputStream extends OutputStream implements DataOutput {
    private final ByteBuf buffer;
    private final int startIndex;
    private final DataOutputStream utf8out = new DataOutputStream(this);

    public ByteBufOutputStream(ByteBuf byteBuf) {
        this.buffer = (ByteBuf) ObjectUtil.checkNotNull(byteBuf, "buffer");
        this.startIndex = byteBuf.writerIndex();
    }

    public ByteBuf buffer() {
        return this.buffer;
    }

    @Override // java.io.OutputStream, java.io.DataOutput
    public void write(byte[] bArr, int i11, int i12) throws IOException {
        if (i12 == 0) {
            return;
        }
        this.buffer.writeBytes(bArr, i11, i12);
    }

    @Override // java.io.DataOutput
    public void writeBoolean(boolean z11) throws IOException {
        this.buffer.writeBoolean(z11);
    }

    @Override // java.io.DataOutput
    public void writeByte(int i11) throws IOException {
        this.buffer.writeByte(i11);
    }

    @Override // java.io.DataOutput
    public void writeBytes(String str) throws IOException {
        this.buffer.writeCharSequence(str, CharsetUtil.US_ASCII);
    }

    @Override // java.io.DataOutput
    public void writeChar(int i11) throws IOException {
        this.buffer.writeChar(i11);
    }

    @Override // java.io.DataOutput
    public void writeChars(String str) throws IOException {
        int length = str.length();
        for (int i11 = 0; i11 < length; i11++) {
            this.buffer.writeChar(str.charAt(i11));
        }
    }

    @Override // java.io.DataOutput
    public void writeDouble(double d11) throws IOException {
        this.buffer.writeDouble(d11);
    }

    @Override // java.io.DataOutput
    public void writeFloat(float f11) throws IOException {
        this.buffer.writeFloat(f11);
    }

    @Override // java.io.DataOutput
    public void writeInt(int i11) throws IOException {
        this.buffer.writeInt(i11);
    }

    @Override // java.io.DataOutput
    public void writeLong(long j11) throws IOException {
        this.buffer.writeLong(j11);
    }

    @Override // java.io.DataOutput
    public void writeShort(int i11) throws IOException {
        this.buffer.writeShort((short) i11);
    }

    @Override // java.io.DataOutput
    public void writeUTF(String str) throws IOException {
        this.utf8out.writeUTF(str);
    }

    public int writtenBytes() {
        return this.buffer.writerIndex() - this.startIndex;
    }

    @Override // java.io.OutputStream, java.io.DataOutput
    public void write(byte[] bArr) throws IOException {
        this.buffer.writeBytes(bArr);
    }

    @Override // java.io.OutputStream, java.io.DataOutput
    public void write(int i11) throws IOException {
        this.buffer.writeByte(i11);
    }
}

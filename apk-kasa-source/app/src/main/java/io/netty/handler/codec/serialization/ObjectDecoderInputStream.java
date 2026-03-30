package io.netty.handler.codec.serialization;

import io.netty.util.internal.ObjectUtil;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectInput;
import java.io.StreamCorruptedException;

/* JADX INFO: loaded from: classes7.dex */
public class ObjectDecoderInputStream extends InputStream implements ObjectInput {
    private final ClassResolver classResolver;

    /* JADX INFO: renamed from: in, reason: collision with root package name */
    private final DataInputStream f78743in;
    private final int maxObjectSize;

    public ObjectDecoderInputStream(InputStream inputStream) {
        this(inputStream, (ClassLoader) null);
    }

    @Override // java.io.InputStream, java.io.ObjectInput
    public int available() throws IOException {
        return this.f78743in.available();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable, java.io.ObjectInput
    public void close() throws IOException {
        this.f78743in.close();
    }

    @Override // java.io.InputStream
    public void mark(int i11) {
        this.f78743in.mark(i11);
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        return this.f78743in.markSupported();
    }

    @Override // java.io.InputStream, java.io.ObjectInput
    public int read() throws IOException {
        return this.f78743in.read();
    }

    @Override // java.io.DataInput
    public final boolean readBoolean() throws IOException {
        return this.f78743in.readBoolean();
    }

    @Override // java.io.DataInput
    public final byte readByte() throws IOException {
        return this.f78743in.readByte();
    }

    @Override // java.io.DataInput
    public final char readChar() throws IOException {
        return this.f78743in.readChar();
    }

    @Override // java.io.DataInput
    public final double readDouble() throws IOException {
        return this.f78743in.readDouble();
    }

    @Override // java.io.DataInput
    public final float readFloat() throws IOException {
        return this.f78743in.readFloat();
    }

    @Override // java.io.DataInput
    public final void readFully(byte[] bArr, int i11, int i12) throws IOException {
        this.f78743in.readFully(bArr, i11, i12);
    }

    @Override // java.io.DataInput
    public final int readInt() throws IOException {
        return this.f78743in.readInt();
    }

    @Override // java.io.DataInput
    @Deprecated
    public final String readLine() throws IOException {
        return this.f78743in.readLine();
    }

    @Override // java.io.DataInput
    public final long readLong() throws IOException {
        return this.f78743in.readLong();
    }

    @Override // java.io.ObjectInput
    public Object readObject() throws IOException, ClassNotFoundException {
        int i11 = readInt();
        if (i11 <= 0) {
            throw new StreamCorruptedException("invalid data length: " + i11);
        }
        if (i11 <= this.maxObjectSize) {
            return new CompactObjectInputStream(this.f78743in, this.classResolver).readObject();
        }
        throw new StreamCorruptedException("data length too big: " + i11 + " (max: " + this.maxObjectSize + ')');
    }

    @Override // java.io.DataInput
    public final short readShort() throws IOException {
        return this.f78743in.readShort();
    }

    @Override // java.io.DataInput
    public final String readUTF() throws IOException {
        return this.f78743in.readUTF();
    }

    @Override // java.io.DataInput
    public final int readUnsignedByte() throws IOException {
        return this.f78743in.readUnsignedByte();
    }

    @Override // java.io.DataInput
    public final int readUnsignedShort() throws IOException {
        return this.f78743in.readUnsignedShort();
    }

    @Override // java.io.InputStream
    public void reset() throws IOException {
        this.f78743in.reset();
    }

    @Override // java.io.InputStream, java.io.ObjectInput
    public long skip(long j11) throws IOException {
        return this.f78743in.skip(j11);
    }

    @Override // java.io.DataInput
    public final int skipBytes(int i11) throws IOException {
        return this.f78743in.skipBytes(i11);
    }

    public ObjectDecoderInputStream(InputStream inputStream, ClassLoader classLoader) {
        this(inputStream, classLoader, 1048576);
    }

    @Override // java.io.InputStream, java.io.ObjectInput
    public final int read(byte[] bArr, int i11, int i12) throws IOException {
        return this.f78743in.read(bArr, i11, i12);
    }

    @Override // java.io.DataInput
    public final void readFully(byte[] bArr) throws IOException {
        this.f78743in.readFully(bArr);
    }

    public ObjectDecoderInputStream(InputStream inputStream, int i11) {
        this(inputStream, null, i11);
    }

    @Override // java.io.InputStream, java.io.ObjectInput
    public final int read(byte[] bArr) throws IOException {
        return this.f78743in.read(bArr);
    }

    public ObjectDecoderInputStream(InputStream inputStream, ClassLoader classLoader, int i11) {
        ObjectUtil.checkNotNull(inputStream, "in");
        ObjectUtil.checkPositive(i11, "maxObjectSize");
        if (inputStream instanceof DataInputStream) {
            this.f78743in = (DataInputStream) inputStream;
        } else {
            this.f78743in = new DataInputStream(inputStream);
        }
        this.classResolver = ClassResolvers.weakCachingResolver(classLoader);
        this.maxObjectSize = i11;
    }
}

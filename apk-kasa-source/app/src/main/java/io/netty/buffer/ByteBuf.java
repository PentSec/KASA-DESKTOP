package io.netty.buffer;

import io.netty.util.ByteProcessor;
import io.netty.util.ReferenceCounted;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.channels.FileChannel;
import java.nio.channels.GatheringByteChannel;
import java.nio.channels.ScatteringByteChannel;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes7.dex */
public abstract class ByteBuf implements ReferenceCounted, Comparable<ByteBuf> {
    public abstract ByteBufAllocator alloc();

    public abstract byte[] array();

    public abstract int arrayOffset();

    public abstract ByteBuf asReadOnly();

    public abstract int bytesBefore(byte b11);

    public abstract int bytesBefore(int i11, byte b11);

    public abstract int bytesBefore(int i11, int i12, byte b11);

    public abstract int capacity();

    public abstract ByteBuf capacity(int i11);

    public abstract ByteBuf clear();

    @Override // java.lang.Comparable
    public abstract int compareTo(ByteBuf byteBuf);

    public abstract ByteBuf copy();

    public abstract ByteBuf copy(int i11, int i12);

    public abstract ByteBuf discardReadBytes();

    public abstract ByteBuf discardSomeReadBytes();

    public abstract ByteBuf duplicate();

    public abstract int ensureWritable(int i11, boolean z11);

    public abstract ByteBuf ensureWritable(int i11);

    public abstract boolean equals(Object obj);

    public abstract int forEachByte(int i11, int i12, ByteProcessor byteProcessor);

    public abstract int forEachByte(ByteProcessor byteProcessor);

    public abstract int forEachByteDesc(int i11, int i12, ByteProcessor byteProcessor);

    public abstract int forEachByteDesc(ByteProcessor byteProcessor);

    public abstract boolean getBoolean(int i11);

    public abstract byte getByte(int i11);

    public abstract int getBytes(int i11, FileChannel fileChannel, long j11, int i12) throws IOException;

    public abstract int getBytes(int i11, GatheringByteChannel gatheringByteChannel, int i12) throws IOException;

    public abstract ByteBuf getBytes(int i11, ByteBuf byteBuf);

    public abstract ByteBuf getBytes(int i11, ByteBuf byteBuf, int i12);

    public abstract ByteBuf getBytes(int i11, ByteBuf byteBuf, int i12, int i13);

    public abstract ByteBuf getBytes(int i11, OutputStream outputStream, int i12) throws IOException;

    public abstract ByteBuf getBytes(int i11, ByteBuffer byteBuffer);

    public abstract ByteBuf getBytes(int i11, byte[] bArr);

    public abstract ByteBuf getBytes(int i11, byte[] bArr, int i12, int i13);

    public abstract char getChar(int i11);

    public abstract CharSequence getCharSequence(int i11, int i12, Charset charset);

    public abstract double getDouble(int i11);

    public double getDoubleLE(int i11) {
        return Double.longBitsToDouble(getLongLE(i11));
    }

    public abstract float getFloat(int i11);

    public float getFloatLE(int i11) {
        return Float.intBitsToFloat(getIntLE(i11));
    }

    public abstract int getInt(int i11);

    public abstract int getIntLE(int i11);

    public abstract long getLong(int i11);

    public abstract long getLongLE(int i11);

    public abstract int getMedium(int i11);

    public abstract int getMediumLE(int i11);

    public abstract short getShort(int i11);

    public abstract short getShortLE(int i11);

    public abstract short getUnsignedByte(int i11);

    public abstract long getUnsignedInt(int i11);

    public abstract long getUnsignedIntLE(int i11);

    public abstract int getUnsignedMedium(int i11);

    public abstract int getUnsignedMediumLE(int i11);

    public abstract int getUnsignedShort(int i11);

    public abstract int getUnsignedShortLE(int i11);

    public abstract boolean hasArray();

    public abstract boolean hasMemoryAddress();

    public abstract int hashCode();

    public abstract int indexOf(int i11, int i12, byte b11);

    public abstract ByteBuffer internalNioBuffer(int i11, int i12);

    boolean isAccessible() {
        return refCnt() != 0;
    }

    public boolean isContiguous() {
        return false;
    }

    public abstract boolean isDirect();

    public abstract boolean isReadOnly();

    public abstract boolean isReadable();

    public abstract boolean isReadable(int i11);

    public abstract boolean isWritable();

    public abstract boolean isWritable(int i11);

    public abstract ByteBuf markReaderIndex();

    public abstract ByteBuf markWriterIndex();

    public abstract int maxCapacity();

    public int maxFastWritableBytes() {
        return writableBytes();
    }

    public abstract int maxWritableBytes();

    public abstract long memoryAddress();

    public abstract ByteBuffer nioBuffer();

    public abstract ByteBuffer nioBuffer(int i11, int i12);

    public abstract int nioBufferCount();

    public abstract ByteBuffer[] nioBuffers();

    public abstract ByteBuffer[] nioBuffers(int i11, int i12);

    @Deprecated
    public abstract ByteBuf order(ByteOrder byteOrder);

    @Deprecated
    public abstract ByteOrder order();

    public abstract boolean readBoolean();

    public abstract byte readByte();

    public abstract int readBytes(FileChannel fileChannel, long j11, int i11) throws IOException;

    public abstract int readBytes(GatheringByteChannel gatheringByteChannel, int i11) throws IOException;

    public abstract ByteBuf readBytes(int i11);

    public abstract ByteBuf readBytes(ByteBuf byteBuf);

    public abstract ByteBuf readBytes(ByteBuf byteBuf, int i11);

    public abstract ByteBuf readBytes(ByteBuf byteBuf, int i11, int i12);

    public abstract ByteBuf readBytes(OutputStream outputStream, int i11) throws IOException;

    public abstract ByteBuf readBytes(ByteBuffer byteBuffer);

    public abstract ByteBuf readBytes(byte[] bArr);

    public abstract ByteBuf readBytes(byte[] bArr, int i11, int i12);

    public abstract char readChar();

    public abstract CharSequence readCharSequence(int i11, Charset charset);

    public abstract double readDouble();

    public double readDoubleLE() {
        return Double.longBitsToDouble(readLongLE());
    }

    public abstract float readFloat();

    public float readFloatLE() {
        return Float.intBitsToFloat(readIntLE());
    }

    public abstract int readInt();

    public abstract int readIntLE();

    public abstract long readLong();

    public abstract long readLongLE();

    public abstract int readMedium();

    public abstract int readMediumLE();

    public abstract ByteBuf readRetainedSlice(int i11);

    public abstract short readShort();

    public abstract short readShortLE();

    public abstract ByteBuf readSlice(int i11);

    public abstract short readUnsignedByte();

    public abstract long readUnsignedInt();

    public abstract long readUnsignedIntLE();

    public abstract int readUnsignedMedium();

    public abstract int readUnsignedMediumLE();

    public abstract int readUnsignedShort();

    public abstract int readUnsignedShortLE();

    public abstract int readableBytes();

    public abstract int readerIndex();

    public abstract ByteBuf readerIndex(int i11);

    public abstract ByteBuf resetReaderIndex();

    public abstract ByteBuf resetWriterIndex();

    @Override // io.netty.util.ReferenceCounted
    public abstract ByteBuf retain();

    @Override // io.netty.util.ReferenceCounted
    public abstract ByteBuf retain(int i11);

    public abstract ByteBuf retainedDuplicate();

    public abstract ByteBuf retainedSlice();

    public abstract ByteBuf retainedSlice(int i11, int i12);

    public abstract ByteBuf setBoolean(int i11, boolean z11);

    public abstract ByteBuf setByte(int i11, int i12);

    public abstract int setBytes(int i11, InputStream inputStream, int i12) throws IOException;

    public abstract int setBytes(int i11, FileChannel fileChannel, long j11, int i12) throws IOException;

    public abstract int setBytes(int i11, ScatteringByteChannel scatteringByteChannel, int i12) throws IOException;

    public abstract ByteBuf setBytes(int i11, ByteBuf byteBuf);

    public abstract ByteBuf setBytes(int i11, ByteBuf byteBuf, int i12);

    public abstract ByteBuf setBytes(int i11, ByteBuf byteBuf, int i12, int i13);

    public abstract ByteBuf setBytes(int i11, ByteBuffer byteBuffer);

    public abstract ByteBuf setBytes(int i11, byte[] bArr);

    public abstract ByteBuf setBytes(int i11, byte[] bArr, int i12, int i13);

    public abstract ByteBuf setChar(int i11, int i12);

    public abstract int setCharSequence(int i11, CharSequence charSequence, Charset charset);

    public abstract ByteBuf setDouble(int i11, double d11);

    public ByteBuf setDoubleLE(int i11, double d11) {
        return setLongLE(i11, Double.doubleToRawLongBits(d11));
    }

    public abstract ByteBuf setFloat(int i11, float f11);

    public ByteBuf setFloatLE(int i11, float f11) {
        return setIntLE(i11, Float.floatToRawIntBits(f11));
    }

    public abstract ByteBuf setIndex(int i11, int i12);

    public abstract ByteBuf setInt(int i11, int i12);

    public abstract ByteBuf setIntLE(int i11, int i12);

    public abstract ByteBuf setLong(int i11, long j11);

    public abstract ByteBuf setLongLE(int i11, long j11);

    public abstract ByteBuf setMedium(int i11, int i12);

    public abstract ByteBuf setMediumLE(int i11, int i12);

    public abstract ByteBuf setShort(int i11, int i12);

    public abstract ByteBuf setShortLE(int i11, int i12);

    public abstract ByteBuf setZero(int i11, int i12);

    public abstract ByteBuf skipBytes(int i11);

    public abstract ByteBuf slice();

    public abstract ByteBuf slice(int i11, int i12);

    public abstract String toString();

    public abstract String toString(int i11, int i12, Charset charset);

    public abstract String toString(Charset charset);

    @Override // io.netty.util.ReferenceCounted
    public abstract ByteBuf touch();

    @Override // io.netty.util.ReferenceCounted
    public abstract ByteBuf touch(Object obj);

    public abstract ByteBuf unwrap();

    public abstract int writableBytes();

    public abstract ByteBuf writeBoolean(boolean z11);

    public abstract ByteBuf writeByte(int i11);

    public abstract int writeBytes(InputStream inputStream, int i11) throws IOException;

    public abstract int writeBytes(FileChannel fileChannel, long j11, int i11) throws IOException;

    public abstract int writeBytes(ScatteringByteChannel scatteringByteChannel, int i11) throws IOException;

    public abstract ByteBuf writeBytes(ByteBuf byteBuf);

    public abstract ByteBuf writeBytes(ByteBuf byteBuf, int i11);

    public abstract ByteBuf writeBytes(ByteBuf byteBuf, int i11, int i12);

    public abstract ByteBuf writeBytes(ByteBuffer byteBuffer);

    public abstract ByteBuf writeBytes(byte[] bArr);

    public abstract ByteBuf writeBytes(byte[] bArr, int i11, int i12);

    public abstract ByteBuf writeChar(int i11);

    public abstract int writeCharSequence(CharSequence charSequence, Charset charset);

    public abstract ByteBuf writeDouble(double d11);

    public ByteBuf writeDoubleLE(double d11) {
        return writeLongLE(Double.doubleToRawLongBits(d11));
    }

    public abstract ByteBuf writeFloat(float f11);

    public ByteBuf writeFloatLE(float f11) {
        return writeIntLE(Float.floatToRawIntBits(f11));
    }

    public abstract ByteBuf writeInt(int i11);

    public abstract ByteBuf writeIntLE(int i11);

    public abstract ByteBuf writeLong(long j11);

    public abstract ByteBuf writeLongLE(long j11);

    public abstract ByteBuf writeMedium(int i11);

    public abstract ByteBuf writeMediumLE(int i11);

    public abstract ByteBuf writeShort(int i11);

    public abstract ByteBuf writeShortLE(int i11);

    public abstract ByteBuf writeZero(int i11);

    public abstract int writerIndex();

    public abstract ByteBuf writerIndex(int i11);
}

package io.netty.buffer;

import io.netty.util.internal.PlatformDependent;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes7.dex */
public class UnpooledUnsafeDirectByteBuf extends UnpooledDirectByteBuf {
    long memoryAddress;

    public UnpooledUnsafeDirectByteBuf(ByteBufAllocator byteBufAllocator, int i11, int i12) {
        super(byteBufAllocator, i11, i12);
    }

    @Override // io.netty.buffer.UnpooledDirectByteBuf, io.netty.buffer.AbstractByteBuf
    protected byte _getByte(int i11) {
        return UnsafeByteBufUtil.getByte(addr(i11));
    }

    @Override // io.netty.buffer.UnpooledDirectByteBuf, io.netty.buffer.AbstractByteBuf
    protected int _getInt(int i11) {
        return UnsafeByteBufUtil.getInt(addr(i11));
    }

    @Override // io.netty.buffer.UnpooledDirectByteBuf, io.netty.buffer.AbstractByteBuf
    protected int _getIntLE(int i11) {
        return UnsafeByteBufUtil.getIntLE(addr(i11));
    }

    @Override // io.netty.buffer.UnpooledDirectByteBuf, io.netty.buffer.AbstractByteBuf
    protected long _getLong(int i11) {
        return UnsafeByteBufUtil.getLong(addr(i11));
    }

    @Override // io.netty.buffer.UnpooledDirectByteBuf, io.netty.buffer.AbstractByteBuf
    protected long _getLongLE(int i11) {
        return UnsafeByteBufUtil.getLongLE(addr(i11));
    }

    @Override // io.netty.buffer.UnpooledDirectByteBuf, io.netty.buffer.AbstractByteBuf
    protected short _getShort(int i11) {
        return UnsafeByteBufUtil.getShort(addr(i11));
    }

    @Override // io.netty.buffer.UnpooledDirectByteBuf, io.netty.buffer.AbstractByteBuf
    protected short _getShortLE(int i11) {
        return UnsafeByteBufUtil.getShortLE(addr(i11));
    }

    @Override // io.netty.buffer.UnpooledDirectByteBuf, io.netty.buffer.AbstractByteBuf
    protected int _getUnsignedMedium(int i11) {
        return UnsafeByteBufUtil.getUnsignedMedium(addr(i11));
    }

    @Override // io.netty.buffer.UnpooledDirectByteBuf, io.netty.buffer.AbstractByteBuf
    protected int _getUnsignedMediumLE(int i11) {
        return UnsafeByteBufUtil.getUnsignedMediumLE(addr(i11));
    }

    @Override // io.netty.buffer.UnpooledDirectByteBuf, io.netty.buffer.AbstractByteBuf
    protected void _setByte(int i11, int i12) {
        UnsafeByteBufUtil.setByte(addr(i11), i12);
    }

    @Override // io.netty.buffer.UnpooledDirectByteBuf, io.netty.buffer.AbstractByteBuf
    protected void _setInt(int i11, int i12) {
        UnsafeByteBufUtil.setInt(addr(i11), i12);
    }

    @Override // io.netty.buffer.UnpooledDirectByteBuf, io.netty.buffer.AbstractByteBuf
    protected void _setIntLE(int i11, int i12) {
        UnsafeByteBufUtil.setIntLE(addr(i11), i12);
    }

    @Override // io.netty.buffer.UnpooledDirectByteBuf, io.netty.buffer.AbstractByteBuf
    protected void _setLong(int i11, long j11) {
        UnsafeByteBufUtil.setLong(addr(i11), j11);
    }

    @Override // io.netty.buffer.UnpooledDirectByteBuf, io.netty.buffer.AbstractByteBuf
    protected void _setLongLE(int i11, long j11) {
        UnsafeByteBufUtil.setLongLE(addr(i11), j11);
    }

    @Override // io.netty.buffer.UnpooledDirectByteBuf, io.netty.buffer.AbstractByteBuf
    protected void _setMedium(int i11, int i12) {
        UnsafeByteBufUtil.setMedium(addr(i11), i12);
    }

    @Override // io.netty.buffer.UnpooledDirectByteBuf, io.netty.buffer.AbstractByteBuf
    protected void _setMediumLE(int i11, int i12) {
        UnsafeByteBufUtil.setMediumLE(addr(i11), i12);
    }

    @Override // io.netty.buffer.UnpooledDirectByteBuf, io.netty.buffer.AbstractByteBuf
    protected void _setShort(int i11, int i12) {
        UnsafeByteBufUtil.setShort(addr(i11), i12);
    }

    @Override // io.netty.buffer.UnpooledDirectByteBuf, io.netty.buffer.AbstractByteBuf
    protected void _setShortLE(int i11, int i12) {
        UnsafeByteBufUtil.setShortLE(addr(i11), i12);
    }

    final long addr(int i11) {
        return this.memoryAddress + ((long) i11);
    }

    @Override // io.netty.buffer.UnpooledDirectByteBuf, io.netty.buffer.ByteBuf
    public ByteBuf copy(int i11, int i12) {
        return UnsafeByteBufUtil.copy(this, addr(i11), i11, i12);
    }

    @Override // io.netty.buffer.UnpooledDirectByteBuf, io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public byte getByte(int i11) {
        checkIndex(i11);
        return _getByte(i11);
    }

    @Override // io.netty.buffer.UnpooledDirectByteBuf, io.netty.buffer.ByteBuf
    public ByteBuf getBytes(int i11, ByteBuf byteBuf, int i12, int i13) {
        UnsafeByteBufUtil.getBytes(this, addr(i11), i11, byteBuf, i12, i13);
        return this;
    }

    @Override // io.netty.buffer.UnpooledDirectByteBuf, io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public int getInt(int i11) {
        checkIndex(i11, 4);
        return _getInt(i11);
    }

    @Override // io.netty.buffer.UnpooledDirectByteBuf, io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public long getLong(int i11) {
        checkIndex(i11, 8);
        return _getLong(i11);
    }

    @Override // io.netty.buffer.UnpooledDirectByteBuf, io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public short getShort(int i11) {
        checkIndex(i11, 2);
        return _getShort(i11);
    }

    @Override // io.netty.buffer.UnpooledDirectByteBuf, io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public int getUnsignedMedium(int i11) {
        checkIndex(i11, 3);
        return _getUnsignedMedium(i11);
    }

    @Override // io.netty.buffer.UnpooledDirectByteBuf, io.netty.buffer.ByteBuf
    public boolean hasMemoryAddress() {
        return true;
    }

    @Override // io.netty.buffer.UnpooledDirectByteBuf, io.netty.buffer.ByteBuf
    public long memoryAddress() {
        ensureAccessible();
        return this.memoryAddress;
    }

    @Override // io.netty.buffer.AbstractByteBuf
    protected SwappedByteBuf newSwappedByteBuf() {
        return PlatformDependent.isUnaligned() ? new UnsafeDirectSwappedByteBuf(this) : super.newSwappedByteBuf();
    }

    @Override // io.netty.buffer.UnpooledDirectByteBuf, io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public ByteBuf setByte(int i11, int i12) {
        checkIndex(i11);
        _setByte(i11, i12);
        return this;
    }

    @Override // io.netty.buffer.UnpooledDirectByteBuf
    final void setByteBuffer(ByteBuffer byteBuffer, boolean z11) {
        super.setByteBuffer(byteBuffer, z11);
        this.memoryAddress = PlatformDependent.directBufferAddress(byteBuffer);
    }

    @Override // io.netty.buffer.UnpooledDirectByteBuf, io.netty.buffer.ByteBuf
    public ByteBuf setBytes(int i11, ByteBuf byteBuf, int i12, int i13) {
        UnsafeByteBufUtil.setBytes(this, addr(i11), i11, byteBuf, i12, i13);
        return this;
    }

    @Override // io.netty.buffer.UnpooledDirectByteBuf, io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public ByteBuf setInt(int i11, int i12) {
        checkIndex(i11, 4);
        _setInt(i11, i12);
        return this;
    }

    @Override // io.netty.buffer.UnpooledDirectByteBuf, io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public ByteBuf setLong(int i11, long j11) {
        checkIndex(i11, 8);
        _setLong(i11, j11);
        return this;
    }

    @Override // io.netty.buffer.UnpooledDirectByteBuf, io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public ByteBuf setMedium(int i11, int i12) {
        checkIndex(i11, 3);
        _setMedium(i11, i12);
        return this;
    }

    @Override // io.netty.buffer.UnpooledDirectByteBuf, io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public ByteBuf setShort(int i11, int i12) {
        checkIndex(i11, 2);
        _setShort(i11, i12);
        return this;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public ByteBuf setZero(int i11, int i12) {
        checkIndex(i11, i12);
        UnsafeByteBufUtil.setZero(addr(i11), i12);
        return this;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public ByteBuf writeZero(int i11) {
        ensureWritable(i11);
        int i12 = this.writerIndex;
        UnsafeByteBufUtil.setZero(addr(i12), i11);
        this.writerIndex = i12 + i11;
        return this;
    }

    protected UnpooledUnsafeDirectByteBuf(ByteBufAllocator byteBufAllocator, ByteBuffer byteBuffer, int i11) {
        super(byteBufAllocator, byteBuffer, i11, false, true);
    }

    @Override // io.netty.buffer.UnpooledDirectByteBuf
    void getBytes(int i11, byte[] bArr, int i12, int i13, boolean z11) {
        UnsafeByteBufUtil.getBytes(this, addr(i11), i11, bArr, i12, i13);
    }

    @Override // io.netty.buffer.UnpooledDirectByteBuf, io.netty.buffer.ByteBuf
    public ByteBuf setBytes(int i11, byte[] bArr, int i12, int i13) {
        UnsafeByteBufUtil.setBytes(this, addr(i11), i11, bArr, i12, i13);
        return this;
    }

    UnpooledUnsafeDirectByteBuf(ByteBufAllocator byteBufAllocator, ByteBuffer byteBuffer, int i11, boolean z11) {
        super(byteBufAllocator, byteBuffer, i11, z11, false);
    }

    @Override // io.netty.buffer.UnpooledDirectByteBuf
    void getBytes(int i11, ByteBuffer byteBuffer, boolean z11) {
        UnsafeByteBufUtil.getBytes(this, addr(i11), i11, byteBuffer);
    }

    @Override // io.netty.buffer.UnpooledDirectByteBuf, io.netty.buffer.ByteBuf
    public ByteBuf setBytes(int i11, ByteBuffer byteBuffer) {
        UnsafeByteBufUtil.setBytes(this, addr(i11), i11, byteBuffer);
        return this;
    }

    @Override // io.netty.buffer.UnpooledDirectByteBuf
    void getBytes(int i11, OutputStream outputStream, int i12, boolean z11) throws IOException {
        UnsafeByteBufUtil.getBytes(this, addr(i11), i11, outputStream, i12);
    }

    @Override // io.netty.buffer.UnpooledDirectByteBuf, io.netty.buffer.ByteBuf
    public int setBytes(int i11, InputStream inputStream, int i12) throws IOException {
        return UnsafeByteBufUtil.setBytes(this, addr(i11), i11, inputStream, i12);
    }
}

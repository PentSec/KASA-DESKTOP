package io.netty.buffer;

import io.netty.util.ByteProcessor;
import io.netty.util.internal.ObjectPool;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.channels.GatheringByteChannel;
import java.nio.channels.ScatteringByteChannel;

/* JADX INFO: loaded from: classes7.dex */
final class PooledSlicedByteBuf extends AbstractPooledDerivedByteBuf {
    private static final ObjectPool<PooledSlicedByteBuf> RECYCLER = ObjectPool.newPool(new ObjectPool.ObjectCreator<PooledSlicedByteBuf>() { // from class: io.netty.buffer.PooledSlicedByteBuf.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // io.netty.util.internal.ObjectPool.ObjectCreator
        public PooledSlicedByteBuf newObject(ObjectPool.Handle<PooledSlicedByteBuf> handle) {
            return new PooledSlicedByteBuf(handle);
        }
    });
    int adjustment;

    private int idx(int i11) {
        return i11 + this.adjustment;
    }

    static PooledSlicedByteBuf newInstance(AbstractByteBuf abstractByteBuf, ByteBuf byteBuf, int i11, int i12) {
        AbstractUnpooledSlicedByteBuf.checkSliceOutOfBounds(i11, i12, abstractByteBuf);
        return newInstance0(abstractByteBuf, byteBuf, i11, i12);
    }

    private static PooledSlicedByteBuf newInstance0(AbstractByteBuf abstractByteBuf, ByteBuf byteBuf, int i11, int i12) {
        PooledSlicedByteBuf pooledSlicedByteBuf = RECYCLER.get();
        pooledSlicedByteBuf.init(abstractByteBuf, byteBuf, 0, i12, i12);
        pooledSlicedByteBuf.discardMarks();
        pooledSlicedByteBuf.adjustment = i11;
        return pooledSlicedByteBuf;
    }

    @Override // io.netty.buffer.AbstractByteBuf
    protected byte _getByte(int i11) {
        return unwrap()._getByte(idx(i11));
    }

    @Override // io.netty.buffer.AbstractByteBuf
    protected int _getInt(int i11) {
        return unwrap()._getInt(idx(i11));
    }

    @Override // io.netty.buffer.AbstractByteBuf
    protected int _getIntLE(int i11) {
        return unwrap()._getIntLE(idx(i11));
    }

    @Override // io.netty.buffer.AbstractByteBuf
    protected long _getLong(int i11) {
        return unwrap()._getLong(idx(i11));
    }

    @Override // io.netty.buffer.AbstractByteBuf
    protected long _getLongLE(int i11) {
        return unwrap()._getLongLE(idx(i11));
    }

    @Override // io.netty.buffer.AbstractByteBuf
    protected short _getShort(int i11) {
        return unwrap()._getShort(idx(i11));
    }

    @Override // io.netty.buffer.AbstractByteBuf
    protected short _getShortLE(int i11) {
        return unwrap()._getShortLE(idx(i11));
    }

    @Override // io.netty.buffer.AbstractByteBuf
    protected int _getUnsignedMedium(int i11) {
        return unwrap()._getUnsignedMedium(idx(i11));
    }

    @Override // io.netty.buffer.AbstractByteBuf
    protected int _getUnsignedMediumLE(int i11) {
        return unwrap()._getUnsignedMediumLE(idx(i11));
    }

    @Override // io.netty.buffer.AbstractByteBuf
    protected void _setByte(int i11, int i12) {
        unwrap()._setByte(idx(i11), i12);
    }

    @Override // io.netty.buffer.AbstractByteBuf
    protected void _setInt(int i11, int i12) {
        unwrap()._setInt(idx(i11), i12);
    }

    @Override // io.netty.buffer.AbstractByteBuf
    protected void _setIntLE(int i11, int i12) {
        unwrap()._setIntLE(idx(i11), i12);
    }

    @Override // io.netty.buffer.AbstractByteBuf
    protected void _setLong(int i11, long j11) {
        unwrap()._setLong(idx(i11), j11);
    }

    @Override // io.netty.buffer.AbstractByteBuf
    protected void _setLongLE(int i11, long j11) {
        unwrap().setLongLE(idx(i11), j11);
    }

    @Override // io.netty.buffer.AbstractByteBuf
    protected void _setMedium(int i11, int i12) {
        unwrap()._setMedium(idx(i11), i12);
    }

    @Override // io.netty.buffer.AbstractByteBuf
    protected void _setMediumLE(int i11, int i12) {
        unwrap()._setMediumLE(idx(i11), i12);
    }

    @Override // io.netty.buffer.AbstractByteBuf
    protected void _setShort(int i11, int i12) {
        unwrap()._setShort(idx(i11), i12);
    }

    @Override // io.netty.buffer.AbstractByteBuf
    protected void _setShortLE(int i11, int i12) {
        unwrap()._setShortLE(idx(i11), i12);
    }

    @Override // io.netty.buffer.ByteBuf
    public int arrayOffset() {
        return idx(unwrap().arrayOffset());
    }

    @Override // io.netty.buffer.ByteBuf
    public int capacity() {
        return maxCapacity();
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf copy(int i11, int i12) {
        checkIndex0(i11, i12);
        return unwrap().copy(idx(i11), i12);
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public ByteBuf duplicate() {
        return duplicate0().setIndex(idx(readerIndex()), idx(writerIndex()));
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public int forEachByte(int i11, int i12, ByteProcessor byteProcessor) {
        checkIndex0(i11, i12);
        int iForEachByte = unwrap().forEachByte(idx(i11), i12, byteProcessor);
        int i13 = this.adjustment;
        if (iForEachByte < i13) {
            return -1;
        }
        return iForEachByte - i13;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public int forEachByteDesc(int i11, int i12, ByteProcessor byteProcessor) {
        checkIndex0(i11, i12);
        int iForEachByteDesc = unwrap().forEachByteDesc(idx(i11), i12, byteProcessor);
        int i13 = this.adjustment;
        if (iForEachByteDesc < i13) {
            return -1;
        }
        return iForEachByteDesc - i13;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public byte getByte(int i11) {
        checkIndex0(i11, 1);
        return unwrap().getByte(idx(i11));
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf getBytes(int i11, ByteBuf byteBuf, int i12, int i13) {
        checkIndex0(i11, i13);
        unwrap().getBytes(idx(i11), byteBuf, i12, i13);
        return this;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public int getInt(int i11) {
        checkIndex0(i11, 4);
        return unwrap().getInt(idx(i11));
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public int getIntLE(int i11) {
        checkIndex0(i11, 4);
        return unwrap().getIntLE(idx(i11));
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public long getLong(int i11) {
        checkIndex0(i11, 8);
        return unwrap().getLong(idx(i11));
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public long getLongLE(int i11) {
        checkIndex0(i11, 8);
        return unwrap().getLongLE(idx(i11));
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public short getShort(int i11) {
        checkIndex0(i11, 2);
        return unwrap().getShort(idx(i11));
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public short getShortLE(int i11) {
        checkIndex0(i11, 2);
        return unwrap().getShortLE(idx(i11));
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public int getUnsignedMedium(int i11) {
        checkIndex0(i11, 3);
        return unwrap().getUnsignedMedium(idx(i11));
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public int getUnsignedMediumLE(int i11) {
        checkIndex0(i11, 3);
        return unwrap().getUnsignedMediumLE(idx(i11));
    }

    @Override // io.netty.buffer.ByteBuf
    public long memoryAddress() {
        return unwrap().memoryAddress() + ((long) this.adjustment);
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuffer nioBuffer(int i11, int i12) {
        checkIndex0(i11, i12);
        return unwrap().nioBuffer(idx(i11), i12);
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuffer[] nioBuffers(int i11, int i12) {
        checkIndex0(i11, i12);
        return unwrap().nioBuffers(idx(i11), i12);
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public ByteBuf retainedDuplicate() {
        return PooledDuplicatedByteBuf.newInstance(unwrap(), this, idx(readerIndex()), idx(writerIndex()));
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public ByteBuf retainedSlice(int i11, int i12) {
        checkIndex0(i11, i12);
        return newInstance0(unwrap(), this, idx(i11), i12);
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public ByteBuf setByte(int i11, int i12) {
        checkIndex0(i11, 1);
        unwrap().setByte(idx(i11), i12);
        return this;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf setBytes(int i11, byte[] bArr, int i12, int i13) {
        checkIndex0(i11, i13);
        unwrap().setBytes(idx(i11), bArr, i12, i13);
        return this;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public ByteBuf setInt(int i11, int i12) {
        checkIndex0(i11, 4);
        unwrap().setInt(idx(i11), i12);
        return this;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public ByteBuf setIntLE(int i11, int i12) {
        checkIndex0(i11, 4);
        unwrap().setIntLE(idx(i11), i12);
        return this;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public ByteBuf setLong(int i11, long j11) {
        checkIndex0(i11, 8);
        unwrap().setLong(idx(i11), j11);
        return this;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public ByteBuf setLongLE(int i11, long j11) {
        checkIndex0(i11, 8);
        unwrap().setLongLE(idx(i11), j11);
        return this;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public ByteBuf setMedium(int i11, int i12) {
        checkIndex0(i11, 3);
        unwrap().setMedium(idx(i11), i12);
        return this;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public ByteBuf setMediumLE(int i11, int i12) {
        checkIndex0(i11, 3);
        unwrap().setMediumLE(idx(i11), i12);
        return this;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public ByteBuf setShort(int i11, int i12) {
        checkIndex0(i11, 2);
        unwrap().setShort(idx(i11), i12);
        return this;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public ByteBuf setShortLE(int i11, int i12) {
        checkIndex0(i11, 2);
        unwrap().setShortLE(idx(i11), i12);
        return this;
    }

    @Override // io.netty.buffer.AbstractPooledDerivedByteBuf, io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public ByteBuf slice(int i11, int i12) {
        checkIndex0(i11, i12);
        return super.slice(idx(i11), i12);
    }

    private PooledSlicedByteBuf(ObjectPool.Handle<PooledSlicedByteBuf> handle) {
        super(handle);
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf capacity(int i11) {
        throw new UnsupportedOperationException("sliced buffer");
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf getBytes(int i11, byte[] bArr, int i12, int i13) {
        checkIndex0(i11, i13);
        unwrap().getBytes(idx(i11), bArr, i12, i13);
        return this;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf setBytes(int i11, ByteBuf byteBuf, int i12, int i13) {
        checkIndex0(i11, i13);
        unwrap().setBytes(idx(i11), byteBuf, i12, i13);
        return this;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf getBytes(int i11, ByteBuffer byteBuffer) {
        checkIndex0(i11, byteBuffer.remaining());
        unwrap().getBytes(idx(i11), byteBuffer);
        return this;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf setBytes(int i11, ByteBuffer byteBuffer) {
        checkIndex0(i11, byteBuffer.remaining());
        unwrap().setBytes(idx(i11), byteBuffer);
        return this;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf getBytes(int i11, OutputStream outputStream, int i12) throws IOException {
        checkIndex0(i11, i12);
        unwrap().getBytes(idx(i11), outputStream, i12);
        return this;
    }

    @Override // io.netty.buffer.ByteBuf
    public int setBytes(int i11, InputStream inputStream, int i12) throws IOException {
        checkIndex0(i11, i12);
        return unwrap().setBytes(idx(i11), inputStream, i12);
    }

    @Override // io.netty.buffer.ByteBuf
    public int getBytes(int i11, GatheringByteChannel gatheringByteChannel, int i12) throws IOException {
        checkIndex0(i11, i12);
        return unwrap().getBytes(idx(i11), gatheringByteChannel, i12);
    }

    @Override // io.netty.buffer.ByteBuf
    public int setBytes(int i11, ScatteringByteChannel scatteringByteChannel, int i12) throws IOException {
        checkIndex0(i11, i12);
        return unwrap().setBytes(idx(i11), scatteringByteChannel, i12);
    }

    @Override // io.netty.buffer.ByteBuf
    public int getBytes(int i11, FileChannel fileChannel, long j11, int i12) throws IOException {
        checkIndex0(i11, i12);
        return unwrap().getBytes(idx(i11), fileChannel, j11, i12);
    }

    @Override // io.netty.buffer.ByteBuf
    public int setBytes(int i11, FileChannel fileChannel, long j11, int i12) throws IOException {
        checkIndex0(i11, i12);
        return unwrap().setBytes(idx(i11), fileChannel, j11, i12);
    }
}

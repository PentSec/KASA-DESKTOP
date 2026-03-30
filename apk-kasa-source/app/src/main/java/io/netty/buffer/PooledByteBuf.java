package io.netty.buffer;

import io.netty.util.internal.ObjectPool;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.channels.ClosedChannelException;
import java.nio.channels.FileChannel;
import java.nio.channels.GatheringByteChannel;
import java.nio.channels.ScatteringByteChannel;

/* JADX INFO: loaded from: classes7.dex */
abstract class PooledByteBuf<T> extends AbstractReferenceCountedByteBuf {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private ByteBufAllocator allocator;
    PoolThreadCache cache;
    protected PoolChunk<T> chunk;
    protected long handle;
    protected int length;
    int maxLength;
    protected T memory;
    protected int offset;
    private final ObjectPool.Handle<PooledByteBuf<T>> recyclerHandle;
    ByteBuffer tmpNioBuf;

    /* JADX WARN: Multi-variable type inference failed */
    protected PooledByteBuf(ObjectPool.Handle<? extends PooledByteBuf<T>> handle, int i11) {
        super(i11);
        this.recyclerHandle = handle;
    }

    private void init0(PoolChunk<T> poolChunk, ByteBuffer byteBuffer, long j11, int i11, int i12, int i13, PoolThreadCache poolThreadCache) {
        this.chunk = poolChunk;
        this.memory = poolChunk.memory;
        this.tmpNioBuf = byteBuffer;
        this.allocator = poolChunk.arena.parent;
        this.cache = poolThreadCache;
        this.handle = j11;
        this.offset = i11;
        this.length = i12;
        this.maxLength = i13;
    }

    private void recycle() {
        this.recyclerHandle.recycle(this);
    }

    final ByteBuffer _internalNioBuffer(int i11, int i12, boolean z11) {
        int iIdx = idx(i11);
        ByteBuffer byteBufferNewInternalNioBuffer = z11 ? newInternalNioBuffer(this.memory) : internalNioBuffer();
        byteBufferNewInternalNioBuffer.limit(i12 + iIdx).position(iIdx);
        return byteBufferNewInternalNioBuffer;
    }

    @Override // io.netty.buffer.ByteBuf
    public final ByteBufAllocator alloc() {
        return this.allocator;
    }

    @Override // io.netty.buffer.ByteBuf
    public final int capacity() {
        return this.length;
    }

    @Override // io.netty.buffer.AbstractReferenceCountedByteBuf
    protected final void deallocate() {
        long j11 = this.handle;
        if (j11 >= 0) {
            this.handle = -1L;
            this.memory = null;
            PoolChunk<T> poolChunk = this.chunk;
            poolChunk.arena.free(poolChunk, this.tmpNioBuf, j11, this.maxLength, this.cache);
            this.tmpNioBuf = null;
            this.chunk = null;
            recycle();
        }
    }

    ByteBuffer duplicateInternalNioBuffer(int i11, int i12) {
        checkIndex(i11, i12);
        return _internalNioBuffer(i11, i12, true);
    }

    @Override // io.netty.buffer.ByteBuf
    public final int getBytes(int i11, GatheringByteChannel gatheringByteChannel, int i12) throws IOException {
        return gatheringByteChannel.write(duplicateInternalNioBuffer(i11, i12));
    }

    protected final int idx(int i11) {
        return this.offset + i11;
    }

    void init(PoolChunk<T> poolChunk, ByteBuffer byteBuffer, long j11, int i11, int i12, int i13, PoolThreadCache poolThreadCache) {
        init0(poolChunk, byteBuffer, j11, i11, i12, i13, poolThreadCache);
    }

    void initUnpooled(PoolChunk<T> poolChunk, int i11) {
        init0(poolChunk, null, 0L, poolChunk.offset, i11, i11, null);
    }

    protected final ByteBuffer internalNioBuffer() {
        ByteBuffer byteBuffer = this.tmpNioBuf;
        if (byteBuffer != null) {
            byteBuffer.clear();
            return byteBuffer;
        }
        ByteBuffer byteBufferNewInternalNioBuffer = newInternalNioBuffer(this.memory);
        this.tmpNioBuf = byteBufferNewInternalNioBuffer;
        return byteBufferNewInternalNioBuffer;
    }

    @Override // io.netty.buffer.ByteBuf
    public final boolean isContiguous() {
        return true;
    }

    @Override // io.netty.buffer.ByteBuf
    public int maxFastWritableBytes() {
        return Math.min(this.maxLength, maxCapacity()) - this.writerIndex;
    }

    protected abstract ByteBuffer newInternalNioBuffer(T t11);

    @Override // io.netty.buffer.ByteBuf
    public final ByteBuffer nioBuffer(int i11, int i12) {
        return duplicateInternalNioBuffer(i11, i12).slice();
    }

    @Override // io.netty.buffer.ByteBuf
    public final int nioBufferCount() {
        return 1;
    }

    @Override // io.netty.buffer.ByteBuf
    public final ByteBuffer[] nioBuffers(int i11, int i12) {
        return new ByteBuffer[]{nioBuffer(i11, i12)};
    }

    @Override // io.netty.buffer.ByteBuf
    public final ByteOrder order() {
        return ByteOrder.BIG_ENDIAN;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public final int readBytes(GatheringByteChannel gatheringByteChannel, int i11) throws IOException {
        checkReadableBytes(i11);
        int iWrite = gatheringByteChannel.write(_internalNioBuffer(this.readerIndex, i11, false));
        this.readerIndex += iWrite;
        return iWrite;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public final ByteBuf retainedDuplicate() {
        return PooledDuplicatedByteBuf.newInstance(this, this, readerIndex(), writerIndex());
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public final ByteBuf retainedSlice() {
        int i11 = readerIndex();
        return retainedSlice(i11, writerIndex() - i11);
    }

    final void reuse(int i11) {
        maxCapacity(i11);
        resetRefCnt();
        setIndex0(0, 0);
        discardMarks();
    }

    @Override // io.netty.buffer.ByteBuf
    public final int setBytes(int i11, ScatteringByteChannel scatteringByteChannel, int i12) throws IOException {
        try {
            return scatteringByteChannel.read(internalNioBuffer(i11, i12));
        } catch (ClosedChannelException unused) {
            return -1;
        }
    }

    @Override // io.netty.buffer.ByteBuf
    public final ByteBuf unwrap() {
        return null;
    }

    @Override // io.netty.buffer.ByteBuf
    public final ByteBuf capacity(int i11) {
        if (i11 == this.length) {
            ensureAccessible();
            return this;
        }
        checkNewCapacity(i11);
        PoolChunk<T> poolChunk = this.chunk;
        if (!poolChunk.unpooled) {
            if (i11 <= this.length) {
                int i12 = this.maxLength;
                if (i11 > (i12 >>> 1) && (i12 > 512 || i11 > i12 - 16)) {
                    this.length = i11;
                    trimIndicesToCapacity(i11);
                    return this;
                }
            } else if (i11 <= this.maxLength) {
                this.length = i11;
                return this;
            }
        }
        poolChunk.arena.reallocate(this, i11, true);
        return this;
    }

    @Override // io.netty.buffer.ByteBuf
    public final int getBytes(int i11, FileChannel fileChannel, long j11, int i12) throws IOException {
        return fileChannel.write(duplicateInternalNioBuffer(i11, i12), j11);
    }

    @Override // io.netty.buffer.ByteBuf
    public final int setBytes(int i11, FileChannel fileChannel, long j11, int i12) throws IOException {
        try {
            return fileChannel.read(internalNioBuffer(i11, i12), j11);
        } catch (ClosedChannelException unused) {
            return -1;
        }
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public final ByteBuf retainedSlice(int i11, int i12) {
        return PooledSlicedByteBuf.newInstance(this, this, i11, i12);
    }

    @Override // io.netty.buffer.ByteBuf
    public final ByteBuffer internalNioBuffer(int i11, int i12) {
        checkIndex(i11, i12);
        return _internalNioBuffer(i11, i12, false);
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public final int readBytes(FileChannel fileChannel, long j11, int i11) throws IOException {
        checkReadableBytes(i11);
        int iWrite = fileChannel.write(_internalNioBuffer(this.readerIndex, i11, false), j11);
        this.readerIndex += iWrite;
        return iWrite;
    }
}

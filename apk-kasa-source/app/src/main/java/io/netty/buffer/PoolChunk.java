package io.netty.buffer;

import java.nio.ByteBuffer;
import java.util.ArrayDeque;
import java.util.Deque;

/* JADX INFO: loaded from: classes7.dex */
final class PoolChunk<T> implements PoolChunkMetric {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final int INTEGER_SIZE_MINUS_ONE = 31;
    final PoolArena<T> arena;
    private final Deque<ByteBuffer> cachedNioBuffers;
    private final int chunkSize;
    private final byte[] depthMap;
    int freeBytes;
    private final int log2ChunkSize;
    private final int maxOrder;
    private final int maxSubpageAllocs;
    final T memory;
    private final byte[] memoryMap;
    PoolChunk<T> next;
    final int offset;
    private final int pageShifts;
    private final int pageSize;
    PoolChunkList<T> parent;
    PoolChunk<T> prev;
    private final int subpageOverflowMask;
    private final PoolSubpage<T>[] subpages;
    final boolean unpooled;
    private final byte unusable;

    PoolChunk(PoolArena<T> poolArena, T t11, int i11, int i12, int i13, int i14, int i15) {
        this.unpooled = false;
        this.arena = poolArena;
        this.memory = t11;
        this.pageSize = i11;
        this.pageShifts = i13;
        this.maxOrder = i12;
        this.chunkSize = i14;
        this.offset = i15;
        this.unusable = (byte) (i12 + 1);
        this.log2ChunkSize = log2(i14);
        this.subpageOverflowMask = ~(i11 - 1);
        this.freeBytes = i14;
        int i16 = 1 << i12;
        this.maxSubpageAllocs = i16;
        byte[] bArr = new byte[i16 << 1];
        this.memoryMap = bArr;
        this.depthMap = new byte[bArr.length];
        int i17 = 1;
        for (int i18 = 0; i18 <= i12; i18++) {
            int i19 = 1 << i18;
            for (int i21 = 0; i21 < i19; i21++) {
                byte b11 = (byte) i18;
                this.memoryMap[i17] = b11;
                this.depthMap[i17] = b11;
                i17++;
            }
        }
        this.subpages = newSubpageArray(this.maxSubpageAllocs);
        this.cachedNioBuffers = new ArrayDeque(8);
    }

    private int allocateNode(int i11) {
        int i12 = 1;
        int i13 = -(1 << i11);
        byte bValue = value(1);
        if (bValue > i11) {
            return -1;
        }
        while (true) {
            if (bValue >= i11 && (i12 & i13) != 0) {
                value(i12);
                setValue(i12, this.unusable);
                updateParentsAlloc(i12);
                return i12;
            }
            i12 <<= 1;
            bValue = value(i12);
            if (bValue > i11) {
                i12 ^= 1;
                bValue = value(i12);
            }
        }
    }

    private long allocateRun(int i11) {
        int iAllocateNode = allocateNode(this.maxOrder - (log2(i11) - this.pageShifts));
        if (iAllocateNode < 0) {
            return iAllocateNode;
        }
        this.freeBytes -= runLength(iAllocateNode);
        return iAllocateNode;
    }

    private long allocateSubpage(int i11) {
        PoolSubpage<T> poolSubpageFindSubpagePoolHead = this.arena.findSubpagePoolHead(i11);
        int i12 = this.maxOrder;
        synchronized (poolSubpageFindSubpagePoolHead) {
            int iAllocateNode = allocateNode(i12);
            if (iAllocateNode < 0) {
                return iAllocateNode;
            }
            PoolSubpage<T>[] poolSubpageArr = this.subpages;
            int i13 = this.pageSize;
            this.freeBytes -= i13;
            int iSubpageIdx = subpageIdx(iAllocateNode);
            PoolSubpage<T> poolSubpage = poolSubpageArr[iSubpageIdx];
            if (poolSubpage == null) {
                PoolSubpage<T> poolSubpage2 = new PoolSubpage<>(poolSubpageFindSubpagePoolHead, this, iAllocateNode, runOffset(iAllocateNode), i13, i11);
                poolSubpageArr[iSubpageIdx] = poolSubpage2;
                poolSubpage = poolSubpage2;
            } else {
                poolSubpage.init(poolSubpageFindSubpagePoolHead, i11);
            }
            return poolSubpage.allocate();
        }
    }

    private static int bitmapIdx(long j11) {
        return (int) (j11 >>> 32);
    }

    private byte depth(int i11) {
        return this.depthMap[i11];
    }

    private static int log2(int i11) {
        return 31 - Integer.numberOfLeadingZeros(i11);
    }

    private static int memoryMapIdx(long j11) {
        return (int) j11;
    }

    private PoolSubpage<T>[] newSubpageArray(int i11) {
        return new PoolSubpage[i11];
    }

    private int runLength(int i11) {
        return 1 << (this.log2ChunkSize - depth(i11));
    }

    private int runOffset(int i11) {
        return ((1 << depth(i11)) ^ i11) * runLength(i11);
    }

    private void setValue(int i11, byte b11) {
        this.memoryMap[i11] = b11;
    }

    private int subpageIdx(int i11) {
        return i11 ^ this.maxSubpageAllocs;
    }

    private void updateParentsAlloc(int i11) {
        while (i11 > 1) {
            int i12 = i11 >>> 1;
            byte bValue = value(i11);
            byte bValue2 = value(i11 ^ 1);
            if (bValue >= bValue2) {
                bValue = bValue2;
            }
            setValue(i12, bValue);
            i11 = i12;
        }
    }

    private void updateParentsFree(int i11) {
        int iDepth = depth(i11) + 1;
        while (i11 > 1) {
            int i12 = i11 >>> 1;
            byte bValue = value(i11);
            byte bValue2 = value(i11 ^ 1);
            iDepth--;
            if (bValue == iDepth && bValue2 == iDepth) {
                setValue(i12, (byte) (iDepth - 1));
            } else {
                if (bValue >= bValue2) {
                    bValue = bValue2;
                }
                setValue(i12, bValue);
            }
            i11 = i12;
        }
    }

    private byte value(int i11) {
        return this.memoryMap[i11];
    }

    boolean allocate(PooledByteBuf<T> pooledByteBuf, int i11, int i12, PoolThreadCache poolThreadCache) {
        long jAllocateRun = (this.subpageOverflowMask & i12) != 0 ? allocateRun(i12) : allocateSubpage(i12);
        if (jAllocateRun < 0) {
            return false;
        }
        Deque<ByteBuffer> deque = this.cachedNioBuffers;
        initBuf(pooledByteBuf, deque != null ? deque.pollLast() : null, jAllocateRun, i11, poolThreadCache);
        return true;
    }

    @Override // io.netty.buffer.PoolChunkMetric
    public int chunkSize() {
        return this.chunkSize;
    }

    void destroy() {
        this.arena.destroyChunk(this);
    }

    void free(long j11, ByteBuffer byteBuffer) {
        Deque<ByteBuffer> deque;
        int iMemoryMapIdx = memoryMapIdx(j11);
        int iBitmapIdx = bitmapIdx(j11);
        if (iBitmapIdx != 0) {
            PoolSubpage<T> poolSubpage = this.subpages[subpageIdx(iMemoryMapIdx)];
            PoolSubpage<T> poolSubpageFindSubpagePoolHead = this.arena.findSubpagePoolHead(poolSubpage.elemSize);
            synchronized (poolSubpageFindSubpagePoolHead) {
                if (poolSubpage.free(poolSubpageFindSubpagePoolHead, iBitmapIdx & 1073741823)) {
                    return;
                }
            }
        }
        this.freeBytes += runLength(iMemoryMapIdx);
        setValue(iMemoryMapIdx, depth(iMemoryMapIdx));
        updateParentsFree(iMemoryMapIdx);
        if (byteBuffer == null || (deque = this.cachedNioBuffers) == null || deque.size() >= PooledByteBufAllocator.DEFAULT_MAX_CACHED_BYTEBUFFERS_PER_CHUNK) {
            return;
        }
        this.cachedNioBuffers.offer(byteBuffer);
    }

    @Override // io.netty.buffer.PoolChunkMetric
    public int freeBytes() {
        int i11;
        synchronized (this.arena) {
            i11 = this.freeBytes;
        }
        return i11;
    }

    void initBuf(PooledByteBuf<T> pooledByteBuf, ByteBuffer byteBuffer, long j11, int i11, PoolThreadCache poolThreadCache) {
        int iMemoryMapIdx = memoryMapIdx(j11);
        int iBitmapIdx = bitmapIdx(j11);
        if (iBitmapIdx != 0) {
            initBufWithSubpage(pooledByteBuf, byteBuffer, j11, iBitmapIdx, i11, poolThreadCache);
        } else {
            value(iMemoryMapIdx);
            pooledByteBuf.init(this, byteBuffer, j11, runOffset(iMemoryMapIdx) + this.offset, i11, runLength(iMemoryMapIdx), poolThreadCache);
        }
    }

    void initBufWithSubpage(PooledByteBuf<T> pooledByteBuf, ByteBuffer byteBuffer, long j11, int i11, PoolThreadCache poolThreadCache) {
        initBufWithSubpage(pooledByteBuf, byteBuffer, j11, bitmapIdx(j11), i11, poolThreadCache);
    }

    public String toString() {
        int i11;
        synchronized (this.arena) {
            i11 = this.freeBytes;
        }
        return "Chunk(" + Integer.toHexString(System.identityHashCode(this)) + ": " + usage(i11) + "%, " + (this.chunkSize - i11) + '/' + this.chunkSize + ')';
    }

    @Override // io.netty.buffer.PoolChunkMetric
    public int usage() {
        int i11;
        synchronized (this.arena) {
            i11 = this.freeBytes;
        }
        return usage(i11);
    }

    private void initBufWithSubpage(PooledByteBuf<T> pooledByteBuf, ByteBuffer byteBuffer, long j11, int i11, int i12, PoolThreadCache poolThreadCache) {
        int iMemoryMapIdx = memoryMapIdx(j11);
        PoolSubpage<T> poolSubpage = this.subpages[subpageIdx(iMemoryMapIdx)];
        int iRunOffset = runOffset(iMemoryMapIdx);
        int i13 = poolSubpage.elemSize;
        pooledByteBuf.init(this, byteBuffer, j11, iRunOffset + ((1073741823 & i11) * i13) + this.offset, i12, i13, poolThreadCache);
    }

    private int usage(int i11) {
        if (i11 == 0) {
            return 100;
        }
        int i12 = (int) ((((long) i11) * 100) / ((long) this.chunkSize));
        if (i12 == 0) {
            return 99;
        }
        return 100 - i12;
    }

    PoolChunk(PoolArena<T> poolArena, T t11, int i11, int i12) {
        this.unpooled = true;
        this.arena = poolArena;
        this.memory = t11;
        this.offset = i12;
        this.memoryMap = null;
        this.depthMap = null;
        this.subpages = null;
        this.subpageOverflowMask = 0;
        this.pageSize = 0;
        this.pageShifts = 0;
        this.maxOrder = 0;
        this.unusable = (byte) (1 + 0);
        this.chunkSize = i11;
        this.log2ChunkSize = log2(i11);
        this.maxSubpageAllocs = 0;
        this.cachedNioBuffers = null;
    }
}

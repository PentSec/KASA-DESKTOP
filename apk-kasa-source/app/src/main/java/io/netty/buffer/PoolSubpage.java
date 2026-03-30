package io.netty.buffer;

/* JADX INFO: loaded from: classes7.dex */
final class PoolSubpage<T> implements PoolSubpageMetric {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private final long[] bitmap;
    private int bitmapLength;
    final PoolChunk<T> chunk;
    boolean doNotDestroy;
    int elemSize;
    private int maxNumElems;
    private final int memoryMapIdx;
    PoolSubpage<T> next;
    private int nextAvail;
    private int numAvail;
    private final int pageSize;
    PoolSubpage<T> prev;
    private final int runOffset;

    PoolSubpage(int i11) {
        this.chunk = null;
        this.memoryMapIdx = -1;
        this.runOffset = -1;
        this.elemSize = -1;
        this.pageSize = i11;
        this.bitmap = null;
    }

    private void addToPool(PoolSubpage<T> poolSubpage) {
        this.prev = poolSubpage;
        PoolSubpage<T> poolSubpage2 = poolSubpage.next;
        this.next = poolSubpage2;
        poolSubpage2.prev = this;
        poolSubpage.next = this;
    }

    private int findNextAvail() {
        long[] jArr = this.bitmap;
        int i11 = this.bitmapLength;
        for (int i12 = 0; i12 < i11; i12++) {
            long j11 = jArr[i12];
            if ((~j11) != 0) {
                return findNextAvail0(i12, j11);
            }
        }
        return -1;
    }

    private int findNextAvail0(int i11, long j11) {
        int i12 = this.maxNumElems;
        int i13 = i11 << 6;
        for (int i14 = 0; i14 < 64; i14++) {
            if ((1 & j11) == 0) {
                int i15 = i13 | i14;
                if (i15 < i12) {
                    return i15;
                }
                return -1;
            }
            j11 >>>= 1;
        }
        return -1;
    }

    private int getNextAvail() {
        int i11 = this.nextAvail;
        if (i11 < 0) {
            return findNextAvail();
        }
        this.nextAvail = -1;
        return i11;
    }

    private void removeFromPool() {
        PoolSubpage<T> poolSubpage = this.prev;
        poolSubpage.next = this.next;
        this.next.prev = poolSubpage;
        this.next = null;
        this.prev = null;
    }

    private void setNextAvail(int i11) {
        this.nextAvail = i11;
    }

    private long toHandle(int i11) {
        return (((long) i11) << 32) | 4611686018427387904L | ((long) this.memoryMapIdx);
    }

    long allocate() {
        if (this.elemSize == 0) {
            return toHandle(0);
        }
        if (this.numAvail == 0 || !this.doNotDestroy) {
            return -1L;
        }
        int nextAvail = getNextAvail();
        int i11 = nextAvail >>> 6;
        long[] jArr = this.bitmap;
        jArr[i11] = jArr[i11] | (1 << (nextAvail & 63));
        int i12 = this.numAvail - 1;
        this.numAvail = i12;
        if (i12 == 0) {
            removeFromPool();
        }
        return toHandle(nextAvail);
    }

    void destroy() {
        PoolChunk<T> poolChunk = this.chunk;
        if (poolChunk != null) {
            poolChunk.destroy();
        }
    }

    @Override // io.netty.buffer.PoolSubpageMetric
    public int elementSize() {
        int i11;
        PoolChunk<T> poolChunk = this.chunk;
        if (poolChunk == null) {
            return -1;
        }
        synchronized (poolChunk.arena) {
            i11 = this.elemSize;
        }
        return i11;
    }

    boolean free(PoolSubpage<T> poolSubpage, int i11) {
        if (this.elemSize == 0) {
            return true;
        }
        int i12 = i11 >>> 6;
        long[] jArr = this.bitmap;
        jArr[i12] = jArr[i12] ^ (1 << (i11 & 63));
        setNextAvail(i11);
        int i13 = this.numAvail;
        int i14 = i13 + 1;
        this.numAvail = i14;
        if (i13 == 0) {
            addToPool(poolSubpage);
            return true;
        }
        if (i14 != this.maxNumElems || this.prev == this.next) {
            return true;
        }
        this.doNotDestroy = false;
        removeFromPool();
        return false;
    }

    void init(PoolSubpage<T> poolSubpage, int i11) {
        this.doNotDestroy = true;
        this.elemSize = i11;
        if (i11 != 0) {
            int i12 = this.pageSize / i11;
            this.numAvail = i12;
            this.maxNumElems = i12;
            this.nextAvail = 0;
            int i13 = i12 >>> 6;
            this.bitmapLength = i13;
            if ((i12 & 63) != 0) {
                this.bitmapLength = i13 + 1;
            }
            for (int i14 = 0; i14 < this.bitmapLength; i14++) {
                this.bitmap[i14] = 0;
            }
        }
        addToPool(poolSubpage);
    }

    @Override // io.netty.buffer.PoolSubpageMetric
    public int maxNumElements() {
        int i11;
        PoolChunk<T> poolChunk = this.chunk;
        if (poolChunk == null) {
            return 0;
        }
        synchronized (poolChunk.arena) {
            i11 = this.maxNumElems;
        }
        return i11;
    }

    @Override // io.netty.buffer.PoolSubpageMetric
    public int numAvailable() {
        int i11;
        PoolChunk<T> poolChunk = this.chunk;
        if (poolChunk == null) {
            return 0;
        }
        synchronized (poolChunk.arena) {
            i11 = this.numAvail;
        }
        return i11;
    }

    @Override // io.netty.buffer.PoolSubpageMetric
    public int pageSize() {
        return this.pageSize;
    }

    public String toString() {
        int i11;
        int i12;
        int i13;
        PoolChunk<T> poolChunk = this.chunk;
        int i14 = -1;
        boolean z11 = true;
        int i15 = 0;
        if (poolChunk == null) {
            i13 = 0;
        } else {
            synchronized (poolChunk.arena) {
                if (this.doNotDestroy) {
                    i14 = this.maxNumElems;
                    i11 = this.numAvail;
                    i12 = this.elemSize;
                } else {
                    i12 = -1;
                    z11 = false;
                    i11 = -1;
                }
            }
            i13 = i11;
            i15 = i14;
            i14 = i12;
        }
        if (!z11) {
            return "(" + this.memoryMapIdx + ": not in use)";
        }
        return "(" + this.memoryMapIdx + ": " + (i15 - i13) + '/' + i15 + ", offset: " + this.runOffset + ", length: " + this.pageSize + ", elemSize: " + i14 + ')';
    }

    PoolSubpage(PoolSubpage<T> poolSubpage, PoolChunk<T> poolChunk, int i11, int i12, int i13, int i14) {
        this.chunk = poolChunk;
        this.memoryMapIdx = i11;
        this.runOffset = i12;
        this.pageSize = i13;
        this.bitmap = new long[i13 >>> 10];
        init(poolSubpage, i14);
    }
}

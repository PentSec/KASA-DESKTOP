package net.jpountz.xxhash;

import net.jpountz.xxhash.StreamingXXHash64;

/* JADX INFO: loaded from: classes8.dex */
final class StreamingXXHash64JNI extends StreamingXXHash64 {
    private long state;

    static class Factory implements StreamingXXHash64.Factory {
        public static final StreamingXXHash64.Factory INSTANCE = new Factory();

        Factory() {
        }

        @Override // net.jpountz.xxhash.StreamingXXHash64.Factory
        public StreamingXXHash64 newStreamingHash(long j11) {
            return new StreamingXXHash64JNI(j11);
        }
    }

    StreamingXXHash64JNI(long j11) {
        super(j11);
        this.state = XXHashJNI.XXH64_init(j11);
    }

    private void checkState() {
        if (this.state == 0) {
            throw new AssertionError("Already finalized");
        }
    }

    @Override // net.jpountz.xxhash.StreamingXXHash64, java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        if (this.state != 0) {
            super.close();
            XXHashJNI.XXH64_free(this.state);
            this.state = 0L;
        }
    }

    protected synchronized void finalize() throws Throwable {
        super.finalize();
        long j11 = this.state;
        if (j11 != 0) {
            XXHashJNI.XXH64_free(j11);
            this.state = 0L;
        }
    }

    @Override // net.jpountz.xxhash.StreamingXXHash64
    public synchronized long getValue() {
        checkState();
        return XXHashJNI.XXH64_digest(this.state);
    }

    @Override // net.jpountz.xxhash.StreamingXXHash64
    public synchronized void reset() {
        checkState();
        XXHashJNI.XXH64_free(this.state);
        this.state = XXHashJNI.XXH64_init(this.seed);
    }

    @Override // net.jpountz.xxhash.StreamingXXHash64
    public synchronized void update(byte[] bArr, int i11, int i12) {
        checkState();
        XXHashJNI.XXH64_update(this.state, bArr, i11, i12);
    }
}

package net.jpountz.xxhash;

/* JADX INFO: loaded from: classes8.dex */
abstract class AbstractStreamingXXHash64Java extends StreamingXXHash64 {
    int memSize;
    final byte[] memory;
    long totalLen;

    /* JADX INFO: renamed from: v1, reason: collision with root package name */
    long f83329v1;

    /* JADX INFO: renamed from: v2, reason: collision with root package name */
    long f83330v2;

    /* JADX INFO: renamed from: v3, reason: collision with root package name */
    long f83331v3;

    /* JADX INFO: renamed from: v4, reason: collision with root package name */
    long f83332v4;

    AbstractStreamingXXHash64Java(long j11) {
        super(j11);
        this.memory = new byte[32];
        reset();
    }

    @Override // net.jpountz.xxhash.StreamingXXHash64
    public void reset() {
        long j11 = this.seed;
        this.f83329v1 = (j11 - 7046029288634856825L) - 4417276706812531889L;
        this.f83330v2 = (-4417276706812531889L) + j11;
        this.f83331v3 = j11 + 0;
        this.f83332v4 = j11 - (-7046029288634856825L);
        this.totalLen = 0L;
        this.memSize = 0;
    }
}

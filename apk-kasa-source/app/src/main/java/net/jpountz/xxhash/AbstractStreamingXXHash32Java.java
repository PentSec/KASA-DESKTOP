package net.jpountz.xxhash;

/* JADX INFO: loaded from: classes8.dex */
abstract class AbstractStreamingXXHash32Java extends StreamingXXHash32 {
    int memSize;
    final byte[] memory;
    long totalLen;

    /* JADX INFO: renamed from: v1, reason: collision with root package name */
    int f83325v1;

    /* JADX INFO: renamed from: v2, reason: collision with root package name */
    int f83326v2;

    /* JADX INFO: renamed from: v3, reason: collision with root package name */
    int f83327v3;

    /* JADX INFO: renamed from: v4, reason: collision with root package name */
    int f83328v4;

    AbstractStreamingXXHash32Java(int i11) {
        super(i11);
        this.memory = new byte[16];
        reset();
    }

    @Override // net.jpountz.xxhash.StreamingXXHash32
    public void reset() {
        int i11 = this.seed;
        this.f83325v1 = (i11 - 1640531535) - 2048144777;
        this.f83326v2 = (-2048144777) + i11;
        this.f83327v3 = i11 + 0;
        this.f83328v4 = i11 - (-1640531535);
        this.totalLen = 0L;
        this.memSize = 0;
    }
}

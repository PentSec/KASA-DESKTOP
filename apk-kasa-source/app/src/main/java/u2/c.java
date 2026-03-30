package u2;

/* JADX INFO: compiled from: WavHeader.java */
/* JADX INFO: loaded from: classes.dex */
final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f90437a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f90438b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f90439c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f90440d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f90441e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f90442f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final byte[] f90443g;

    public c(int formatType, int numChannels, int frameRateHz, int averageBytesPerSecond, int blockSize, int bitsPerSample, byte[] extraData) {
        this.f90437a = formatType;
        this.f90438b = numChannels;
        this.f90439c = frameRateHz;
        this.f90440d = averageBytesPerSecond;
        this.f90441e = blockSize;
        this.f90442f = bitsPerSample;
        this.f90443g = extraData;
    }
}

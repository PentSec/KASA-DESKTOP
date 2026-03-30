package k2;

/* JADX INFO: compiled from: VorbisBitArray.java */
/* JADX INFO: loaded from: classes.dex */
public final class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f80565a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f80566b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f80567c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f80568d;

    public z(byte[] data) {
        this.f80565a = data;
        this.f80566b = data.length;
    }

    private void a() {
        int i11;
        int i12 = this.f80567c;
        com.google.android.exoplayer2.util.a.g(i12 >= 0 && (i12 < (i11 = this.f80566b) || (i12 == i11 && this.f80568d == 0)));
    }

    public int b() {
        return (this.f80567c * 8) + this.f80568d;
    }

    public boolean c() {
        boolean z11 = (((this.f80565a[this.f80567c] & 255) >> this.f80568d) & 1) == 1;
        e(1);
        return z11;
    }

    public int d(int numBits) {
        int i11 = this.f80567c;
        int iMin = Math.min(numBits, 8 - this.f80568d);
        int i12 = i11 + 1;
        int i13 = ((this.f80565a[i11] & 255) >> this.f80568d) & (255 >> (8 - iMin));
        while (iMin < numBits) {
            i13 |= (this.f80565a[i12] & 255) << iMin;
            iMin += 8;
            i12++;
        }
        int i14 = i13 & ((-1) >>> (32 - numBits));
        e(numBits);
        return i14;
    }

    public void e(int numBits) {
        int i11 = numBits / 8;
        int i12 = this.f80567c + i11;
        this.f80567c = i12;
        int i13 = this.f80568d + (numBits - (i11 * 8));
        this.f80568d = i13;
        if (i13 > 7) {
            this.f80567c = i12 + 1;
            this.f80568d = i13 - 8;
        }
        a();
    }
}

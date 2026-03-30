package re0;

/* JADX INFO: compiled from: LuminanceSource.java */
/* JADX INFO: loaded from: classes4.dex */
public abstract class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f88050a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f88051b;

    protected f(int i11, int i12) {
        this.f88050a = i11;
        this.f88051b = i12;
    }

    public final int a() {
        return this.f88051b;
    }

    public abstract byte[] b(int i11, byte[] bArr);

    public final int c() {
        return this.f88050a;
    }

    public final String toString() {
        int i11 = this.f88050a;
        byte[] bArrB = new byte[i11];
        StringBuilder sb2 = new StringBuilder(this.f88051b * (i11 + 1));
        for (int i12 = 0; i12 < this.f88051b; i12++) {
            bArrB = b(i12, bArrB);
            for (int i13 = 0; i13 < this.f88050a; i13++) {
                int i14 = bArrB[i13] & 255;
                sb2.append(i14 < 64 ? '#' : i14 < 128 ? '+' : i14 < 192 ? '.' : ' ');
            }
            sb2.append('\n');
        }
        return sb2.toString();
    }
}

package org.bouncycastle.crypto.prng;

/* JADX INFO: loaded from: classes8.dex */
public class c implements g {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static long f85014f = 10;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private org.bouncycastle.crypto.g f85017c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private byte[] f85018d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private byte[] f85019e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f85016b = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f85015a = 1;

    public c(org.bouncycastle.crypto.g gVar) {
        this.f85017c = gVar;
        this.f85019e = new byte[gVar.g()];
        this.f85018d = new byte[gVar.g()];
    }

    private void d() {
        g(this.f85019e);
        long j11 = this.f85016b;
        this.f85016b = 1 + j11;
        e(j11);
        f(this.f85019e);
    }

    private void e(long j11) {
        for (int i11 = 0; i11 != 8; i11++) {
            this.f85017c.c((byte) j11);
            j11 >>>= 8;
        }
    }

    private void f(byte[] bArr) {
        this.f85017c.doFinal(bArr, 0);
    }

    private void g(byte[] bArr) {
        this.f85017c.update(bArr, 0, bArr.length);
    }

    private void h() {
        long j11 = this.f85015a;
        this.f85015a = 1 + j11;
        e(j11);
        g(this.f85018d);
        g(this.f85019e);
        f(this.f85018d);
        if (this.f85015a % f85014f == 0) {
            d();
        }
    }

    @Override // org.bouncycastle.crypto.prng.g
    public void a(long j11) {
        synchronized (this) {
            e(j11);
            g(this.f85019e);
            f(this.f85019e);
        }
    }

    @Override // org.bouncycastle.crypto.prng.g
    public void b(byte[] bArr) {
        synchronized (this) {
            g(bArr);
            g(this.f85019e);
            f(this.f85019e);
        }
    }

    @Override // org.bouncycastle.crypto.prng.g
    public void c(byte[] bArr) {
        i(bArr, 0, bArr.length);
    }

    public void i(byte[] bArr, int i11, int i12) {
        synchronized (this) {
            h();
            int i13 = i12 + i11;
            int i14 = 0;
            while (i11 != i13) {
                if (i14 == this.f85018d.length) {
                    h();
                    i14 = 0;
                }
                bArr[i11] = this.f85018d[i14];
                i11++;
                i14++;
            }
        }
    }
}

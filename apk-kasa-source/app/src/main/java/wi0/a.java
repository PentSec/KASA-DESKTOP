package wi0;

import org.bouncycastle.crypto.j;
import vi0.g0;

/* JADX INFO: loaded from: classes8.dex */
public class a implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private byte[] f92159a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private byte[] f92160b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f92161c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private org.bouncycastle.crypto.prng.d f92162d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private j f92163e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f92164f;

    public a(j jVar, int i11, org.bouncycastle.crypto.prng.d dVar, byte[] bArr, byte[] bArr2) {
        if (i11 > d.b(jVar)) {
            throw new IllegalArgumentException("Requested security strength is not supported by the derivation function");
        }
        if (dVar.b() < i11) {
            throw new IllegalArgumentException("Not enough entropy for security strength required");
        }
        this.f92164f = i11;
        this.f92162d = dVar;
        this.f92163e = jVar;
        byte[] bArrM = org.bouncycastle.util.a.m(c(), bArr2, bArr);
        byte[] bArr3 = new byte[jVar.a()];
        this.f92159a = bArr3;
        byte[] bArr4 = new byte[bArr3.length];
        this.f92160b = bArr4;
        org.bouncycastle.util.a.u(bArr4, (byte) 1);
        d(bArrM);
        this.f92161c = 1L;
    }

    private byte[] c() {
        byte[] bArrA = this.f92162d.a();
        if (bArrA.length >= (this.f92164f + 7) / 8) {
            return bArrA;
        }
        throw new IllegalStateException("Insufficient entropy provided by entropy source");
    }

    private void d(byte[] bArr) {
        e(bArr, (byte) 0);
        if (bArr != null) {
            e(bArr, (byte) 1);
        }
    }

    private void e(byte[] bArr, byte b11) {
        this.f92163e.d(new g0(this.f92159a));
        j jVar = this.f92163e;
        byte[] bArr2 = this.f92160b;
        jVar.update(bArr2, 0, bArr2.length);
        this.f92163e.c(b11);
        if (bArr != null) {
            this.f92163e.update(bArr, 0, bArr.length);
        }
        this.f92163e.doFinal(this.f92159a, 0);
        this.f92163e.d(new g0(this.f92159a));
        j jVar2 = this.f92163e;
        byte[] bArr3 = this.f92160b;
        jVar2.update(bArr3, 0, bArr3.length);
        this.f92163e.doFinal(this.f92160b, 0);
    }

    @Override // wi0.c
    public int a(byte[] bArr, byte[] bArr2, boolean z11) {
        int length = bArr.length * 8;
        if (length > 262144) {
            throw new IllegalArgumentException("Number of bits per request limited to 262144");
        }
        if (this.f92161c > 140737488355328L) {
            return -1;
        }
        if (z11) {
            b(bArr2);
            bArr2 = null;
        }
        if (bArr2 != null) {
            d(bArr2);
        }
        int length2 = bArr.length;
        byte[] bArr3 = new byte[length2];
        int length3 = bArr.length / this.f92160b.length;
        this.f92163e.d(new g0(this.f92159a));
        for (int i11 = 0; i11 < length3; i11++) {
            j jVar = this.f92163e;
            byte[] bArr4 = this.f92160b;
            jVar.update(bArr4, 0, bArr4.length);
            this.f92163e.doFinal(this.f92160b, 0);
            byte[] bArr5 = this.f92160b;
            System.arraycopy(bArr5, 0, bArr3, bArr5.length * i11, bArr5.length);
        }
        byte[] bArr6 = this.f92160b;
        if (bArr6.length * length3 < length2) {
            this.f92163e.update(bArr6, 0, bArr6.length);
            this.f92163e.doFinal(this.f92160b, 0);
            byte[] bArr7 = this.f92160b;
            System.arraycopy(bArr7, 0, bArr3, bArr7.length * length3, length2 - (length3 * bArr7.length));
        }
        d(bArr2);
        this.f92161c++;
        System.arraycopy(bArr3, 0, bArr, 0, bArr.length);
        return length;
    }

    @Override // wi0.c
    public void b(byte[] bArr) {
        d(org.bouncycastle.util.a.l(c(), bArr));
        this.f92161c = 1L;
    }
}

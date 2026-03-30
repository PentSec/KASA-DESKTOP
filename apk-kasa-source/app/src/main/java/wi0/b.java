package wi0;

import java.util.Hashtable;
import org.bouncycastle.crypto.g;

/* JADX INFO: loaded from: classes8.dex */
public class b implements c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final byte[] f92165h = {1};

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final Hashtable f92166i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private g f92167a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private byte[] f92168b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private byte[] f92169c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f92170d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private org.bouncycastle.crypto.prng.d f92171e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f92172f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f92173g;

    static {
        Hashtable hashtable = new Hashtable();
        f92166i = hashtable;
        hashtable.put("SHA-1", org.bouncycastle.util.d.b(440));
        hashtable.put("SHA-224", org.bouncycastle.util.d.b(440));
        hashtable.put("SHA-256", org.bouncycastle.util.d.b(440));
        hashtable.put("SHA-512/256", org.bouncycastle.util.d.b(440));
        hashtable.put("SHA-512/224", org.bouncycastle.util.d.b(440));
        hashtable.put("SHA-384", org.bouncycastle.util.d.b(888));
        hashtable.put("SHA-512", org.bouncycastle.util.d.b(888));
    }

    public b(g gVar, int i11, org.bouncycastle.crypto.prng.d dVar, byte[] bArr, byte[] bArr2) {
        if (i11 > d.a(gVar)) {
            throw new IllegalArgumentException("Requested security strength is not supported by the derivation function");
        }
        if (dVar.b() < i11) {
            throw new IllegalArgumentException("Not enough entropy for security strength required");
        }
        this.f92167a = gVar;
        this.f92171e = dVar;
        this.f92172f = i11;
        this.f92173g = ((Integer) f92166i.get(gVar.b())).intValue();
        byte[] bArrC = d.c(this.f92167a, org.bouncycastle.util.a.m(e(), bArr2, bArr), this.f92173g);
        this.f92168b = bArrC;
        byte[] bArr3 = new byte[bArrC.length + 1];
        System.arraycopy(bArrC, 0, bArr3, 1, bArrC.length);
        this.f92169c = d.c(this.f92167a, bArr3, this.f92173g);
        this.f92170d = 1L;
    }

    private void c(byte[] bArr, byte[] bArr2) {
        int i11 = 0;
        for (int i12 = 1; i12 <= bArr2.length; i12++) {
            int i13 = (bArr[bArr.length - i12] & 255) + (bArr2[bArr2.length - i12] & 255) + i11;
            i11 = i13 > 255 ? 1 : 0;
            bArr[bArr.length - i12] = (byte) i13;
        }
        for (int length = bArr2.length + 1; length <= bArr.length; length++) {
            int i14 = (bArr[bArr.length - length] & 255) + i11;
            i11 = i14 > 255 ? 1 : 0;
            bArr[bArr.length - length] = (byte) i14;
        }
    }

    private void d(byte[] bArr, byte[] bArr2) {
        this.f92167a.update(bArr, 0, bArr.length);
        this.f92167a.doFinal(bArr2, 0);
    }

    private byte[] e() {
        byte[] bArrA = this.f92171e.a();
        if (bArrA.length >= (this.f92172f + 7) / 8) {
            return bArrA;
        }
        throw new IllegalStateException("Insufficient entropy provided by entropy source");
    }

    private byte[] f(byte[] bArr) {
        byte[] bArr2 = new byte[this.f92167a.g()];
        d(bArr, bArr2);
        return bArr2;
    }

    private byte[] g(byte[] bArr, int i11) {
        int i12 = i11 / 8;
        int iG = i12 / this.f92167a.g();
        byte[] bArr2 = new byte[bArr.length];
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        byte[] bArr3 = new byte[i12];
        int iG2 = this.f92167a.g();
        byte[] bArr4 = new byte[iG2];
        for (int i13 = 0; i13 <= iG; i13++) {
            d(bArr2, bArr4);
            int i14 = i13 * iG2;
            int i15 = i12 - i14;
            if (i15 > iG2) {
                i15 = iG2;
            }
            System.arraycopy(bArr4, 0, bArr3, i14, i15);
            c(bArr2, f92165h);
        }
        return bArr3;
    }

    @Override // wi0.c
    public int a(byte[] bArr, byte[] bArr2, boolean z11) {
        int length = bArr.length * 8;
        if (length > 262144) {
            throw new IllegalArgumentException("Number of bits per request limited to 262144");
        }
        if (this.f92170d > 140737488355328L) {
            return -1;
        }
        if (z11) {
            b(bArr2);
            bArr2 = null;
        }
        if (bArr2 != null) {
            byte[] bArr3 = this.f92168b;
            byte[] bArr4 = new byte[bArr3.length + 1 + bArr2.length];
            bArr4[0] = 2;
            System.arraycopy(bArr3, 0, bArr4, 1, bArr3.length);
            System.arraycopy(bArr2, 0, bArr4, this.f92168b.length + 1, bArr2.length);
            c(this.f92168b, f(bArr4));
        }
        byte[] bArrG = g(this.f92168b, length);
        byte[] bArr5 = this.f92168b;
        byte[] bArr6 = new byte[bArr5.length + 1];
        System.arraycopy(bArr5, 0, bArr6, 1, bArr5.length);
        bArr6[0] = 3;
        c(this.f92168b, f(bArr6));
        c(this.f92168b, this.f92169c);
        c(this.f92168b, new byte[]{(byte) (r6 >> 24), (byte) (r6 >> 16), (byte) (r6 >> 8), (byte) this.f92170d});
        this.f92170d++;
        System.arraycopy(bArrG, 0, bArr, 0, bArr.length);
        return length;
    }

    @Override // wi0.c
    public void b(byte[] bArr) {
        byte[] bArrC = d.c(this.f92167a, org.bouncycastle.util.a.n(f92165h, this.f92168b, e(), bArr), this.f92173g);
        this.f92168b = bArrC;
        byte[] bArr2 = new byte[bArrC.length + 1];
        bArr2[0] = 0;
        System.arraycopy(bArrC, 0, bArr2, 1, bArrC.length);
        this.f92169c = d.c(this.f92167a, bArr2, this.f92173g);
        this.f92170d = 1L;
    }
}

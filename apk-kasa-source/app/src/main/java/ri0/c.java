package ri0;

import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.OutputLengthException;
import org.bouncycastle.crypto.e;
import org.bouncycastle.crypto.j;
import org.bouncycastle.util.f;
import vi0.g0;
import vi0.h0;

/* JADX INFO: loaded from: classes8.dex */
public class c implements j {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f88341c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f88342d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f88343e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f88344f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f88345g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f88346h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f88347i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f88348j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f88349k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f88350l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f88351m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f88352n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f88353o;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f88356r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f88357s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f88358t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f88359u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f88360v;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f88340b = new byte[1];

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final byte[] f88354p = new byte[16];

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f88355q = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final org.bouncycastle.crypto.c f88339a = null;

    private static final long e(int i11, int i12) {
        return (((long) i11) & 4294967295L) * ((long) i12);
    }

    private void f() {
        int i11 = this.f88355q;
        if (i11 < 16) {
            this.f88354p[i11] = 1;
            for (int i12 = i11 + 1; i12 < 16; i12++) {
                this.f88354p[i12] = 0;
            }
        }
        long jG = ((long) f.g(this.f88354p, 0)) & 4294967295L;
        long jG2 = ((long) f.g(this.f88354p, 4)) & 4294967295L;
        long jG3 = ((long) f.g(this.f88354p, 8)) & 4294967295L;
        long jG4 = 4294967295L & ((long) f.g(this.f88354p, 12));
        int i13 = (int) (((long) this.f88356r) + (jG & 67108863));
        this.f88356r = i13;
        this.f88357s = (int) (((long) this.f88357s) + ((((jG2 << 32) | jG) >>> 26) & 67108863));
        this.f88358t = (int) (((long) this.f88358t) + (((jG2 | (jG3 << 32)) >>> 20) & 67108863));
        this.f88359u = (int) (((long) this.f88359u) + ((((jG4 << 32) | jG3) >>> 14) & 67108863));
        int i14 = (int) (((long) this.f88360v) + (jG4 >>> 8));
        this.f88360v = i14;
        if (this.f88355q == 16) {
            this.f88360v = i14 + 16777216;
        }
        long jE = e(i13, this.f88341c) + e(this.f88357s, this.f88349k) + e(this.f88358t, this.f88348j) + e(this.f88359u, this.f88347i) + e(this.f88360v, this.f88346h);
        long jE2 = e(this.f88356r, this.f88342d) + e(this.f88357s, this.f88341c) + e(this.f88358t, this.f88349k) + e(this.f88359u, this.f88348j) + e(this.f88360v, this.f88347i);
        long jE3 = e(this.f88356r, this.f88343e) + e(this.f88357s, this.f88342d) + e(this.f88358t, this.f88341c) + e(this.f88359u, this.f88349k) + e(this.f88360v, this.f88348j);
        long jE4 = e(this.f88356r, this.f88344f) + e(this.f88357s, this.f88343e) + e(this.f88358t, this.f88342d) + e(this.f88359u, this.f88341c) + e(this.f88360v, this.f88349k);
        long jE5 = e(this.f88356r, this.f88345g) + e(this.f88357s, this.f88344f) + e(this.f88358t, this.f88343e) + e(this.f88359u, this.f88342d) + e(this.f88360v, this.f88341c);
        long j11 = jE2 + (jE >>> 26);
        long j12 = jE3 + (j11 >>> 26);
        this.f88358t = ((int) j12) & 67108863;
        long j13 = jE4 + (j12 >>> 26);
        this.f88359u = ((int) j13) & 67108863;
        long j14 = jE5 + (j13 >>> 26);
        this.f88360v = ((int) j14) & 67108863;
        int i15 = (((int) jE) & 67108863) + (((int) (j14 >>> 26)) * 5);
        this.f88357s = (((int) j11) & 67108863) + (i15 >>> 26);
        this.f88356r = i15 & 67108863;
    }

    private void g(byte[] bArr, byte[] bArr2) {
        if (bArr.length != 32) {
            throw new IllegalArgumentException("Poly1305 key must be 256 bits.");
        }
        int i11 = 16;
        if (this.f88339a != null && (bArr2 == null || bArr2.length != 16)) {
            throw new IllegalArgumentException("Poly1305 requires a 128 bit IV.");
        }
        int iG = f.g(bArr, 0);
        int iG2 = f.g(bArr, 4);
        int iG3 = f.g(bArr, 8);
        int iG4 = f.g(bArr, 12);
        this.f88341c = 67108863 & iG;
        int i12 = ((iG >>> 26) | (iG2 << 6)) & 67108611;
        this.f88342d = i12;
        int i13 = ((iG2 >>> 20) | (iG3 << 12)) & 67092735;
        this.f88343e = i13;
        int i14 = ((iG3 >>> 14) | (iG4 << 18)) & 66076671;
        this.f88344f = i14;
        int i15 = (iG4 >>> 8) & 1048575;
        this.f88345g = i15;
        this.f88346h = i12 * 5;
        this.f88347i = i13 * 5;
        this.f88348j = i14 * 5;
        this.f88349k = i15 * 5;
        org.bouncycastle.crypto.c cVar = this.f88339a;
        if (cVar != null) {
            byte[] bArr3 = new byte[16];
            cVar.a(true, new g0(bArr, 16, 16));
            this.f88339a.d(bArr2, 0, bArr3, 0);
            i11 = 0;
            bArr = bArr3;
        }
        this.f88350l = f.g(bArr, i11 + 0);
        this.f88351m = f.g(bArr, i11 + 4);
        this.f88352n = f.g(bArr, i11 + 8);
        this.f88353o = f.g(bArr, i11 + 12);
    }

    @Override // org.bouncycastle.crypto.j
    public int a() {
        return 16;
    }

    @Override // org.bouncycastle.crypto.j
    public String b() {
        if (this.f88339a == null) {
            return "Poly1305";
        }
        return "Poly1305-" + this.f88339a.b();
    }

    @Override // org.bouncycastle.crypto.j
    public void c(byte b11) throws IllegalStateException {
        byte[] bArr = this.f88340b;
        bArr[0] = b11;
        update(bArr, 0, 1);
    }

    @Override // org.bouncycastle.crypto.j
    public void d(e eVar) throws IllegalArgumentException {
        byte[] bArrA;
        if (this.f88339a == null) {
            bArrA = null;
        } else {
            if (!(eVar instanceof h0)) {
                throw new IllegalArgumentException("Poly1305 requires an IV when used with a block cipher.");
            }
            h0 h0Var = (h0) eVar;
            bArrA = h0Var.a();
            eVar = h0Var.b();
        }
        if (!(eVar instanceof g0)) {
            throw new IllegalArgumentException("Poly1305 requires a key.");
        }
        g(((g0) eVar).a(), bArrA);
        reset();
    }

    @Override // org.bouncycastle.crypto.j
    public int doFinal(byte[] bArr, int i11) throws IllegalStateException, DataLengthException {
        if (i11 + 16 > bArr.length) {
            throw new OutputLengthException("Output buffer is too short.");
        }
        if (this.f88355q > 0) {
            f();
        }
        int i12 = this.f88357s;
        int i13 = this.f88356r;
        int i14 = i12 + (i13 >>> 26);
        int i15 = this.f88358t + (i14 >>> 26);
        int i16 = this.f88359u + (i15 >>> 26);
        int i17 = i15 & 67108863;
        int i18 = this.f88360v + (i16 >>> 26);
        int i19 = i16 & 67108863;
        int i21 = (i13 & 67108863) + ((i18 >>> 26) * 5);
        int i22 = i18 & 67108863;
        int i23 = (i14 & 67108863) + (i21 >>> 26);
        int i24 = i21 & 67108863;
        int i25 = i24 + 5;
        int i26 = (i25 >>> 26) + i23;
        int i27 = (i26 >>> 26) + i17;
        int i28 = (i27 >>> 26) + i19;
        int i29 = 67108863 & i28;
        int i31 = ((i28 >>> 26) + i22) - 67108864;
        int i32 = (i31 >>> 31) - 1;
        int i33 = ~i32;
        int i34 = (i24 & i33) | (i25 & 67108863 & i32);
        this.f88356r = i34;
        int i35 = (i23 & i33) | (i26 & 67108863 & i32);
        this.f88357s = i35;
        int i36 = (i17 & i33) | (i27 & 67108863 & i32);
        this.f88358t = i36;
        int i37 = (i29 & i32) | (i19 & i33);
        this.f88359u = i37;
        int i38 = (i22 & i33) | (i31 & i32);
        this.f88360v = i38;
        long j11 = (((long) (i34 | (i35 << 26))) & 4294967295L) + (((long) this.f88350l) & 4294967295L);
        long j12 = (((long) ((i35 >>> 6) | (i36 << 20))) & 4294967295L) + (((long) this.f88351m) & 4294967295L);
        long j13 = (((long) ((i36 >>> 12) | (i37 << 14))) & 4294967295L) + (((long) this.f88352n) & 4294967295L);
        long j14 = (((long) ((i37 >>> 18) | (i38 << 8))) & 4294967295L) + (4294967295L & ((long) this.f88353o));
        f.e((int) j11, bArr, i11);
        long j15 = j12 + (j11 >>> 32);
        f.e((int) j15, bArr, i11 + 4);
        long j16 = j13 + (j15 >>> 32);
        f.e((int) j16, bArr, i11 + 8);
        f.e((int) (j14 + (j16 >>> 32)), bArr, i11 + 12);
        reset();
        return 16;
    }

    @Override // org.bouncycastle.crypto.j
    public void reset() {
        this.f88355q = 0;
        this.f88360v = 0;
        this.f88359u = 0;
        this.f88358t = 0;
        this.f88357s = 0;
        this.f88356r = 0;
    }

    @Override // org.bouncycastle.crypto.j
    public void update(byte[] bArr, int i11, int i12) throws IllegalStateException, DataLengthException {
        int i13 = 0;
        while (i12 > i13) {
            if (this.f88355q == 16) {
                f();
                this.f88355q = 0;
            }
            int iMin = Math.min(i12 - i13, 16 - this.f88355q);
            System.arraycopy(bArr, i13 + i11, this.f88354p, this.f88355q, iMin);
            i13 += iMin;
            this.f88355q += iMin;
        }
    }
}

package si0;

import org.bouncycastle.crypto.InvalidCipherTextException;
import org.bouncycastle.crypto.OutputLengthException;
import vi0.g0;
import vi0.h0;

/* JADX INFO: loaded from: classes8.dex */
public class d implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private org.bouncycastle.crypto.c f89016a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ti0.c f89017b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ti0.b f89018c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f89019d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f89020e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f89021f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private byte[] f89022g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private byte[] f89023h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private byte[] f89024i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private byte[] f89025j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private byte[] f89026k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private byte[] f89027l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private byte[] f89028m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private byte[] f89029n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private byte[] f89030o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private byte[] f89031p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private byte[] f89032q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f89033r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f89034s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private long f89035t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private byte[] f89036u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f89037v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private long f89038w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private long f89039x;

    public d(org.bouncycastle.crypto.c cVar) {
        this(cVar, null);
    }

    private void d() {
        if (this.f89020e) {
            return;
        }
        if (!this.f89019d) {
            throw new IllegalStateException("GCM cipher needs to be initialised");
        }
        throw new IllegalStateException("GCM cipher cannot be reused for encryption");
    }

    private void e(byte[] bArr, byte[] bArr2, int i11) {
        for (int i12 = 0; i12 < i11; i12 += 16) {
            h(bArr, bArr2, i12, Math.min(i11 - i12, 16));
        }
    }

    private void f(byte[] bArr, byte[] bArr2) {
        ti0.d.l(bArr, bArr2);
        this.f89017b.a(bArr);
    }

    private void g(byte[] bArr, byte[] bArr2, int i11) {
        ti0.d.m(bArr, bArr2, i11);
        this.f89017b.a(bArr);
    }

    private void h(byte[] bArr, byte[] bArr2, int i11, int i12) {
        ti0.d.n(bArr, bArr2, i11, i12);
        this.f89017b.a(bArr);
    }

    private void i(byte[] bArr) {
        int i11 = this.f89033r;
        if (i11 == 0) {
            throw new IllegalStateException("Attempt to process too many blocks");
        }
        this.f89033r = i11 - 1;
        byte[] bArr2 = this.f89032q;
        int i12 = (bArr2[15] & 255) + 1;
        bArr2[15] = (byte) i12;
        int i13 = (i12 >>> 8) + (bArr2[14] & 255);
        bArr2[14] = (byte) i13;
        int i14 = (i13 >>> 8) + (bArr2[13] & 255);
        bArr2[13] = (byte) i14;
        bArr2[12] = (byte) ((i14 >>> 8) + (bArr2[12] & 255));
        this.f89016a.d(bArr2, 0, bArr, 0);
    }

    private void j() {
        if (this.f89038w > 0) {
            System.arraycopy(this.f89030o, 0, this.f89031p, 0, 16);
            this.f89039x = this.f89038w;
        }
        int i11 = this.f89037v;
        if (i11 > 0) {
            h(this.f89031p, this.f89036u, 0, i11);
            this.f89039x += (long) this.f89037v;
        }
        if (this.f89039x > 0) {
            System.arraycopy(this.f89031p, 0, this.f89029n, 0, 16);
        }
    }

    private void l(byte[] bArr, int i11, byte[] bArr2, int i12) {
        if (bArr2.length - i12 < 16) {
            throw new OutputLengthException("Output buffer too short");
        }
        if (this.f89035t == 0) {
            j();
        }
        byte[] bArr3 = new byte[16];
        i(bArr3);
        if (this.f89019d) {
            ti0.d.m(bArr3, bArr, i11);
            f(this.f89029n, bArr3);
            System.arraycopy(bArr3, 0, bArr2, i12, 16);
        } else {
            g(this.f89029n, bArr, i11);
            ti0.d.k(bArr3, 0, bArr, i11, bArr2, i12);
        }
        this.f89035t += 16;
    }

    private void m(byte[] bArr, int i11, int i12, byte[] bArr2, int i13) {
        byte[] bArr3 = new byte[16];
        i(bArr3);
        if (this.f89019d) {
            ti0.d.j(bArr, i11, bArr3, 0, i12);
            h(this.f89029n, bArr, i11, i12);
        } else {
            h(this.f89029n, bArr, i11, i12);
            ti0.d.j(bArr, i11, bArr3, 0, i12);
        }
        System.arraycopy(bArr, i11, bArr2, i13, i12);
        this.f89035t += (long) i12;
    }

    private void n(boolean z11) {
        this.f89016a.reset();
        this.f89029n = new byte[16];
        this.f89030o = new byte[16];
        this.f89031p = new byte[16];
        this.f89036u = new byte[16];
        this.f89037v = 0;
        this.f89038w = 0L;
        this.f89039x = 0L;
        this.f89032q = org.bouncycastle.util.a.g(this.f89026k);
        this.f89033r = -2;
        this.f89034s = 0;
        this.f89035t = 0L;
        byte[] bArr = this.f89027l;
        if (bArr != null) {
            org.bouncycastle.util.a.u(bArr, (byte) 0);
        }
        if (z11) {
            this.f89028m = null;
        }
        if (this.f89019d) {
            this.f89020e = false;
            return;
        }
        byte[] bArr2 = this.f89024i;
        if (bArr2 != null) {
            k(bArr2, 0, bArr2.length);
        }
    }

    @Override // si0.a
    public void a(boolean z11, org.bouncycastle.crypto.e eVar) throws IllegalArgumentException {
        byte[] bArrA;
        g0 g0VarB;
        byte[] bArr;
        this.f89019d = z11;
        this.f89028m = null;
        this.f89020e = true;
        if (eVar instanceof vi0.a) {
            vi0.a aVar = (vi0.a) eVar;
            bArrA = aVar.d();
            this.f89024i = aVar.a();
            int iC = aVar.c();
            if (iC < 32 || iC > 128 || iC % 8 != 0) {
                throw new IllegalArgumentException("Invalid value for MAC size: " + iC);
            }
            this.f89021f = iC / 8;
            g0VarB = aVar.b();
        } else {
            if (!(eVar instanceof h0)) {
                throw new IllegalArgumentException("invalid parameters passed to GCM");
            }
            h0 h0Var = (h0) eVar;
            bArrA = h0Var.a();
            this.f89024i = null;
            this.f89021f = 16;
            g0VarB = (g0) h0Var.b();
        }
        this.f89027l = new byte[z11 ? 16 : this.f89021f + 16];
        if (bArrA == null || bArrA.length < 1) {
            throw new IllegalArgumentException("IV must be at least 1 byte");
        }
        if (z11 && (bArr = this.f89023h) != null && org.bouncycastle.util.a.c(bArr, bArrA)) {
            if (g0VarB == null) {
                throw new IllegalArgumentException("cannot reuse nonce for GCM encryption");
            }
            byte[] bArr2 = this.f89022g;
            if (bArr2 != null && org.bouncycastle.util.a.c(bArr2, g0VarB.a())) {
                throw new IllegalArgumentException("cannot reuse nonce for GCM encryption");
            }
        }
        this.f89023h = bArrA;
        if (g0VarB != null) {
            this.f89022g = g0VarB.a();
        }
        if (g0VarB != null) {
            this.f89016a.a(true, g0VarB);
            byte[] bArr3 = new byte[16];
            this.f89025j = bArr3;
            this.f89016a.d(bArr3, 0, bArr3, 0);
            this.f89017b.init(this.f89025j);
            this.f89018c = null;
        } else if (this.f89025j == null) {
            throw new IllegalArgumentException("Key must be specified in initial init");
        }
        byte[] bArr4 = new byte[16];
        this.f89026k = bArr4;
        byte[] bArr5 = this.f89023h;
        if (bArr5.length == 12) {
            System.arraycopy(bArr5, 0, bArr4, 0, bArr5.length);
            this.f89026k[15] = 1;
        } else {
            e(bArr4, bArr5, bArr5.length);
            byte[] bArr6 = new byte[16];
            org.bouncycastle.util.f.l(((long) this.f89023h.length) * 8, bArr6, 8);
            f(this.f89026k, bArr6);
        }
        this.f89029n = new byte[16];
        this.f89030o = new byte[16];
        this.f89031p = new byte[16];
        this.f89036u = new byte[16];
        this.f89037v = 0;
        this.f89038w = 0L;
        this.f89039x = 0L;
        this.f89032q = org.bouncycastle.util.a.g(this.f89026k);
        this.f89033r = -2;
        this.f89034s = 0;
        this.f89035t = 0L;
        byte[] bArr7 = this.f89024i;
        if (bArr7 != null) {
            k(bArr7, 0, bArr7.length);
        }
    }

    @Override // si0.a
    public int b(int i11) {
        int i12 = i11 + this.f89034s;
        if (this.f89019d) {
            return i12 + this.f89021f;
        }
        int i13 = this.f89021f;
        if (i12 < i13) {
            return 0;
        }
        return i12 - i13;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0033 A[LOOP:1: B:14:0x0031->B:15:0x0033, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0041  */
    @Override // si0.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int c(byte[] r8, int r9, int r10, byte[] r11, int r12) throws org.bouncycastle.crypto.DataLengthException {
        /*
            r7 = this;
            r7.d()
            int r0 = r8.length
            int r0 = r0 - r9
            if (r0 < r10) goto L74
            boolean r0 = r7.f89019d
            r1 = 16
            r2 = 0
            if (r0 == 0) goto L49
            int r0 = r7.f89034s
            if (r0 == 0) goto L30
        L12:
            if (r10 <= 0) goto L30
            int r10 = r10 + (-1)
            byte[] r0 = r7.f89027l
            int r3 = r7.f89034s
            int r4 = r9 + 1
            r9 = r8[r9]
            r0[r3] = r9
            int r3 = r3 + 1
            r7.f89034s = r3
            if (r3 != r1) goto L2e
            r7.l(r0, r2, r11, r12)
            r7.f89034s = r2
            r0 = r1
            r9 = r4
            goto L31
        L2e:
            r9 = r4
            goto L12
        L30:
            r0 = r2
        L31:
            if (r10 < r1) goto L3f
            int r3 = r12 + r0
            r7.l(r8, r9, r11, r3)
            int r9 = r9 + 16
            int r10 = r10 + (-16)
            int r0 = r0 + 16
            goto L31
        L3f:
            if (r10 <= 0) goto L73
            byte[] r11 = r7.f89027l
            java.lang.System.arraycopy(r8, r9, r11, r2, r10)
            r7.f89034s = r10
            goto L73
        L49:
            r0 = r2
            r3 = r0
        L4b:
            if (r3 >= r10) goto L73
            byte[] r4 = r7.f89027l
            int r5 = r7.f89034s
            int r6 = r9 + r3
            r6 = r8[r6]
            r4[r5] = r6
            int r5 = r5 + 1
            r7.f89034s = r5
            int r6 = r4.length
            if (r5 != r6) goto L70
            int r5 = r12 + r0
            r7.l(r4, r2, r11, r5)
            byte[] r4 = r7.f89027l
            int r5 = r7.f89021f
            java.lang.System.arraycopy(r4, r1, r4, r2, r5)
            int r4 = r7.f89021f
            r7.f89034s = r4
            int r0 = r0 + 16
        L70:
            int r3 = r3 + 1
            goto L4b
        L73:
            return r0
        L74:
            org.bouncycastle.crypto.DataLengthException r8 = new org.bouncycastle.crypto.DataLengthException
            java.lang.String r9 = "Input buffer too short"
            r8.<init>(r9)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: si0.d.c(byte[], int, int, byte[], int):int");
    }

    @Override // si0.a
    public int doFinal(byte[] bArr, int i11) throws InvalidCipherTextException, IllegalStateException {
        d();
        if (this.f89035t == 0) {
            j();
        }
        int i12 = this.f89034s;
        if (!this.f89019d) {
            int i13 = this.f89021f;
            if (i12 < i13) {
                throw new InvalidCipherTextException("data too short");
            }
            i12 -= i13;
            if (bArr.length - i11 < i12) {
                throw new OutputLengthException("Output buffer too short");
            }
        } else if (bArr.length - i11 < this.f89021f + i12) {
            throw new OutputLengthException("Output buffer too short");
        }
        if (i12 > 0) {
            m(this.f89027l, 0, i12, bArr, i11);
        }
        long j11 = this.f89038w;
        int i14 = this.f89037v;
        long j12 = j11 + ((long) i14);
        this.f89038w = j12;
        if (j12 > this.f89039x) {
            if (i14 > 0) {
                h(this.f89030o, this.f89036u, 0, i14);
            }
            if (this.f89039x > 0) {
                ti0.d.l(this.f89030o, this.f89031p);
            }
            long j13 = ((this.f89035t * 8) + 127) >>> 7;
            byte[] bArr2 = new byte[16];
            if (this.f89018c == null) {
                ti0.a aVar = new ti0.a();
                this.f89018c = aVar;
                aVar.init(this.f89025j);
            }
            this.f89018c.a(j13, bArr2);
            ti0.d.e(this.f89030o, bArr2);
            ti0.d.l(this.f89029n, this.f89030o);
        }
        byte[] bArr3 = new byte[16];
        org.bouncycastle.util.f.l(this.f89038w * 8, bArr3, 0);
        org.bouncycastle.util.f.l(this.f89035t * 8, bArr3, 8);
        f(this.f89029n, bArr3);
        byte[] bArr4 = new byte[16];
        this.f89016a.d(this.f89026k, 0, bArr4, 0);
        ti0.d.l(bArr4, this.f89029n);
        int i15 = this.f89021f;
        byte[] bArr5 = new byte[i15];
        this.f89028m = bArr5;
        System.arraycopy(bArr4, 0, bArr5, 0, i15);
        if (this.f89019d) {
            System.arraycopy(this.f89028m, 0, bArr, i11 + this.f89034s, this.f89021f);
            i12 += this.f89021f;
        } else {
            int i16 = this.f89021f;
            byte[] bArr6 = new byte[i16];
            System.arraycopy(this.f89027l, i12, bArr6, 0, i16);
            if (!org.bouncycastle.util.a.o(this.f89028m, bArr6)) {
                throw new InvalidCipherTextException("mac check in GCM failed");
            }
        }
        n(false);
        return i12;
    }

    public void k(byte[] bArr, int i11, int i12) {
        d();
        for (int i13 = 0; i13 < i12; i13++) {
            byte[] bArr2 = this.f89036u;
            int i14 = this.f89037v;
            bArr2[i14] = bArr[i11 + i13];
            int i15 = i14 + 1;
            this.f89037v = i15;
            if (i15 == 16) {
                f(this.f89030o, bArr2);
                this.f89037v = 0;
                this.f89038w += 16;
            }
        }
    }

    public d(org.bouncycastle.crypto.c cVar, ti0.c cVar2) {
        if (cVar.getBlockSize() != 16) {
            throw new IllegalArgumentException("cipher required with a block size of 16.");
        }
        cVar2 = cVar2 == null ? new ti0.e() : cVar2;
        this.f89016a = cVar;
        this.f89017b = cVar2;
    }
}

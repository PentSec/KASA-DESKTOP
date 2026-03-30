package org.bouncycastle.pqc.crypto.xmss;

import java.io.IOException;

/* JADX INFO: loaded from: classes8.dex */
public final class p extends n {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final o f85417c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f85418d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final byte[] f85419e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final byte[] f85420f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final byte[] f85421g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final byte[] f85422i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final BDSStateMap f85423k;

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final o f85424a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f85425b = 0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private byte[] f85426c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private byte[] f85427d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private byte[] f85428e = null;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private byte[] f85429f = null;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private BDSStateMap f85430g = null;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private byte[] f85431h = null;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private t f85432i = null;

        public b(o oVar) {
            this.f85424a = oVar;
        }

        public p j() {
            return new p(this);
        }

        public b k(BDSStateMap bDSStateMap) {
            this.f85430g = bDSStateMap;
            return this;
        }

        public b l(long j11) {
            this.f85425b = j11;
            return this;
        }

        public b m(byte[] bArr) {
            this.f85428e = w.c(bArr);
            return this;
        }

        public b n(byte[] bArr) {
            this.f85429f = w.c(bArr);
            return this;
        }

        public b o(byte[] bArr) {
            this.f85427d = w.c(bArr);
            return this;
        }

        public b p(byte[] bArr) {
            this.f85426c = w.c(bArr);
            return this;
        }
    }

    private p(b bVar) {
        super(true, bVar.f85424a.a().b());
        o oVar = bVar.f85424a;
        this.f85417c = oVar;
        if (oVar == null) {
            throw new NullPointerException("params == null");
        }
        int iB = oVar.b();
        byte[] bArr = bVar.f85431h;
        if (bArr != null) {
            if (bVar.f85432i == null) {
                throw new NullPointerException("xmss == null");
            }
            int iC = oVar.c();
            int i11 = (iC + 7) / 8;
            long jA = w.a(bArr, 0, i11);
            this.f85418d = jA;
            if (!w.l(iC, jA)) {
                throw new IllegalArgumentException("index out of bounds");
            }
            int i12 = i11 + 0;
            this.f85419e = w.g(bArr, i12, iB);
            int i13 = i12 + iB;
            this.f85420f = w.g(bArr, i13, iB);
            int i14 = i13 + iB;
            this.f85421g = w.g(bArr, i14, iB);
            int i15 = i14 + iB;
            this.f85422i = w.g(bArr, i15, iB);
            int i16 = i15 + iB;
            try {
                this.f85423k = ((BDSStateMap) w.f(w.g(bArr, i16, bArr.length - i16), BDSStateMap.class)).withWOTSDigest(c.b(bVar.f85432i.b().b()));
                return;
            } catch (IOException e11) {
                throw new IllegalArgumentException(e11.getMessage(), e11);
            } catch (ClassNotFoundException e12) {
                throw new IllegalArgumentException(e12.getMessage(), e12);
            }
        }
        this.f85418d = bVar.f85425b;
        byte[] bArr2 = bVar.f85426c;
        if (bArr2 == null) {
            this.f85419e = new byte[iB];
        } else {
            if (bArr2.length != iB) {
                throw new IllegalArgumentException("size of secretKeySeed needs to be equal size of digest");
            }
            this.f85419e = bArr2;
        }
        byte[] bArr3 = bVar.f85427d;
        if (bArr3 == null) {
            this.f85420f = new byte[iB];
        } else {
            if (bArr3.length != iB) {
                throw new IllegalArgumentException("size of secretKeyPRF needs to be equal size of digest");
            }
            this.f85420f = bArr3;
        }
        byte[] bArr4 = bVar.f85428e;
        if (bArr4 == null) {
            this.f85421g = new byte[iB];
        } else {
            if (bArr4.length != iB) {
                throw new IllegalArgumentException("size of publicSeed needs to be equal size of digest");
            }
            this.f85421g = bArr4;
        }
        byte[] bArr5 = bVar.f85429f;
        if (bArr5 == null) {
            this.f85422i = new byte[iB];
        } else {
            if (bArr5.length != iB) {
                throw new IllegalArgumentException("size of root needs to be equal size of digest");
            }
            this.f85422i = bArr5;
        }
        BDSStateMap bDSStateMap = bVar.f85430g;
        if (bDSStateMap == null) {
            if (!w.l(oVar.c(), bVar.f85425b) || bArr4 == null || bArr2 == null) {
                this.f85423k = new BDSStateMap();
                return;
            }
            bDSStateMap = new BDSStateMap(oVar, bVar.f85425b, bArr4, bArr2);
        }
        this.f85423k = bDSStateMap;
    }

    public long c() {
        return this.f85418d;
    }

    public o d() {
        return this.f85417c;
    }

    public long e() {
        return (1 << d().c()) - c();
    }

    public byte[] f() {
        int iB = this.f85417c.b();
        int iC = (this.f85417c.c() + 7) / 8;
        byte[] bArr = new byte[iC + iB + iB + iB + iB];
        w.e(bArr, w.p(this.f85418d, iC), 0);
        int i11 = iC + 0;
        w.e(bArr, this.f85419e, i11);
        int i12 = i11 + iB;
        w.e(bArr, this.f85420f, i12);
        int i13 = i12 + iB;
        w.e(bArr, this.f85421g, i13);
        w.e(bArr, this.f85422i, i13 + iB);
        try {
            return org.bouncycastle.util.a.l(bArr, w.o(this.f85423k));
        } catch (IOException e11) {
            throw new IllegalStateException("error serializing bds state: " + e11.getMessage(), e11);
        }
    }
}

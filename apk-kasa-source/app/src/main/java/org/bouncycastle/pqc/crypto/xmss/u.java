package org.bouncycastle.pqc.crypto.xmss;

import java.io.IOException;
import org.bouncycastle.pqc.crypto.xmss.g;

/* JADX INFO: loaded from: classes8.dex */
public final class u extends m {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final t f85444c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final byte[] f85445d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final byte[] f85446e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final byte[] f85447f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final byte[] f85448g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final BDS f85449i;

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final t f85450a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f85451b = 0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private byte[] f85452c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private byte[] f85453d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private byte[] f85454e = null;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private byte[] f85455f = null;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private BDS f85456g = null;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private byte[] f85457h = null;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private t f85458i = null;

        public b(t tVar) {
            this.f85450a = tVar;
        }

        public u j() {
            return new u(this);
        }

        public b k(BDS bds) {
            this.f85456g = bds;
            return this;
        }

        public b l(int i11) {
            this.f85451b = i11;
            return this;
        }

        public b m(byte[] bArr) {
            this.f85454e = w.c(bArr);
            return this;
        }

        public b n(byte[] bArr) {
            this.f85455f = w.c(bArr);
            return this;
        }

        public b o(byte[] bArr) {
            this.f85453d = w.c(bArr);
            return this;
        }

        public b p(byte[] bArr) {
            this.f85452c = w.c(bArr);
            return this;
        }
    }

    private u(b bVar) {
        super(true, bVar.f85450a.b().b());
        t tVar = bVar.f85450a;
        this.f85444c = tVar;
        if (tVar == null) {
            throw new NullPointerException("params == null");
        }
        int iC = tVar.c();
        byte[] bArr = bVar.f85457h;
        if (bArr != null) {
            if (bVar.f85458i == null) {
                throw new NullPointerException("xmss == null");
            }
            int iD = tVar.d();
            int iA = org.bouncycastle.util.f.a(bArr, 0);
            if (!w.l(iD, iA)) {
                throw new IllegalArgumentException("index out of bounds");
            }
            this.f85445d = w.g(bArr, 4, iC);
            int i11 = 4 + iC;
            this.f85446e = w.g(bArr, i11, iC);
            int i12 = i11 + iC;
            this.f85447f = w.g(bArr, i12, iC);
            int i13 = i12 + iC;
            this.f85448g = w.g(bArr, i13, iC);
            int i14 = i13 + iC;
            try {
                BDS bds = (BDS) w.f(w.g(bArr, i14, bArr.length - i14), BDS.class);
                if (bds.getIndex() != iA) {
                    throw new IllegalStateException("serialized BDS has wrong index");
                }
                this.f85449i = bds.withWOTSDigest(c.b(bVar.f85458i.b().b()));
                return;
            } catch (IOException e11) {
                throw new IllegalArgumentException(e11.getMessage(), e11);
            } catch (ClassNotFoundException e12) {
                throw new IllegalArgumentException(e12.getMessage(), e12);
            }
        }
        byte[] bArr2 = bVar.f85452c;
        if (bArr2 == null) {
            this.f85445d = new byte[iC];
        } else {
            if (bArr2.length != iC) {
                throw new IllegalArgumentException("size of secretKeySeed needs to be equal size of digest");
            }
            this.f85445d = bArr2;
        }
        byte[] bArr3 = bVar.f85453d;
        if (bArr3 == null) {
            this.f85446e = new byte[iC];
        } else {
            if (bArr3.length != iC) {
                throw new IllegalArgumentException("size of secretKeyPRF needs to be equal size of digest");
            }
            this.f85446e = bArr3;
        }
        byte[] bArr4 = bVar.f85454e;
        if (bArr4 == null) {
            this.f85447f = new byte[iC];
        } else {
            if (bArr4.length != iC) {
                throw new IllegalArgumentException("size of publicSeed needs to be equal size of digest");
            }
            this.f85447f = bArr4;
        }
        byte[] bArr5 = bVar.f85455f;
        if (bArr5 == null) {
            this.f85448g = new byte[iC];
        } else {
            if (bArr5.length != iC) {
                throw new IllegalArgumentException("size of root needs to be equal size of digest");
            }
            this.f85448g = bArr5;
        }
        BDS bds2 = bVar.f85456g;
        this.f85449i = bds2 == null ? (bVar.f85451b >= (1 << tVar.d()) + (-2) || bArr4 == null || bArr2 == null) ? new BDS(tVar, bVar.f85451b) : new BDS(tVar, bArr4, bArr2, (g) new g.b().l(), bVar.f85451b) : bds2;
    }

    public int c() {
        return this.f85449i.getIndex();
    }

    public t d() {
        return this.f85444c;
    }

    public long e() {
        return (1 << d().d()) - ((long) c());
    }

    public byte[] f() {
        int iC = this.f85444c.c();
        byte[] bArr = new byte[iC + 4 + iC + iC + iC];
        org.bouncycastle.util.f.d(this.f85449i.getIndex(), bArr, 0);
        w.e(bArr, this.f85445d, 4);
        int i11 = 4 + iC;
        w.e(bArr, this.f85446e, i11);
        int i12 = i11 + iC;
        w.e(bArr, this.f85447f, i12);
        w.e(bArr, this.f85448g, i12 + iC);
        try {
            return org.bouncycastle.util.a.l(bArr, w.o(this.f85449i));
        } catch (IOException e11) {
            throw new RuntimeException("error serializing bds state: " + e11.getMessage());
        }
    }
}

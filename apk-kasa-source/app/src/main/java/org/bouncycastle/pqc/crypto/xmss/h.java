package org.bouncycastle.pqc.crypto.xmss;

import org.bouncycastle.pqc.crypto.xmss.g;

/* JADX INFO: loaded from: classes8.dex */
final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final j f85388a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final e f85389b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private byte[] f85390c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private byte[] f85391d;

    protected h(j jVar) {
        if (jVar == null) {
            throw new NullPointerException("params == null");
        }
        this.f85388a = jVar;
        int iB = jVar.b();
        this.f85389b = new e(jVar.a(), iB);
        this.f85390c = new byte[iB];
        this.f85391d = new byte[iB];
    }

    private byte[] a(byte[] bArr, int i11, int i12, g gVar) {
        int iB = this.f85388a.b();
        if (bArr == null) {
            throw new NullPointerException("startHash == null");
        }
        if (bArr.length != iB) {
            throw new IllegalArgumentException("startHash needs to be " + iB + "bytes");
        }
        if (gVar == null) {
            throw new NullPointerException("otsHashAddress == null");
        }
        if (gVar.d() == null) {
            throw new NullPointerException("otsHashAddress byte array == null");
        }
        int i13 = i11 + i12;
        if (i13 > this.f85388a.d() - 1) {
            throw new IllegalArgumentException("max chain length must not be greater than w");
        }
        if (i12 == 0) {
            return bArr;
        }
        byte[] bArrA = a(bArr, i11, i12 - 1, gVar);
        g gVar2 = (g) new g.b().g(gVar.b()).h(gVar.c()).p(gVar.g()).n(gVar.e()).o(i13 - 1).f(0).l();
        byte[] bArrC = this.f85389b.c(this.f85391d, gVar2.d());
        byte[] bArrC2 = this.f85389b.c(this.f85391d, ((g) new g.b().g(gVar2.b()).h(gVar2.c()).p(gVar2.g()).n(gVar2.e()).o(gVar2.f()).f(1).l()).d());
        byte[] bArr2 = new byte[iB];
        for (int i14 = 0; i14 < iB; i14++) {
            bArr2[i14] = (byte) (bArrA[i14] ^ bArrC2[i14]);
        }
        return this.f85389b.a(bArrC, bArr2);
    }

    private byte[] b(int i11) {
        if (i11 < 0 || i11 >= this.f85388a.c()) {
            throw new IllegalArgumentException("index out of bounds");
        }
        return this.f85389b.c(this.f85390c, w.p(i11, 32));
    }

    protected e c() {
        return this.f85389b;
    }

    protected j d() {
        return this.f85388a;
    }

    protected k e(g gVar) {
        if (gVar == null) {
            throw new NullPointerException("otsHashAddress == null");
        }
        byte[][] bArr = new byte[this.f85388a.c()][];
        for (int i11 = 0; i11 < this.f85388a.c(); i11++) {
            gVar = (g) new g.b().g(gVar.b()).h(gVar.c()).p(gVar.g()).n(i11).o(gVar.f()).f(gVar.a()).l();
            bArr[i11] = a(b(i11), 0, this.f85388a.d() - 1, gVar);
        }
        return new k(this.f85388a, bArr);
    }

    protected byte[] f() {
        return org.bouncycastle.util.a.g(this.f85391d);
    }

    protected byte[] g(byte[] bArr, g gVar) {
        return this.f85389b.c(bArr, ((g) new g.b().g(gVar.b()).h(gVar.c()).p(gVar.g()).l()).d());
    }

    void h(byte[] bArr, byte[] bArr2) {
        if (bArr == null) {
            throw new NullPointerException("secretKeySeed == null");
        }
        if (bArr.length != this.f85388a.b()) {
            throw new IllegalArgumentException("size of secretKeySeed needs to be equal to size of digest");
        }
        if (bArr2 == null) {
            throw new NullPointerException("publicSeed == null");
        }
        if (bArr2.length != this.f85388a.b()) {
            throw new IllegalArgumentException("size of publicSeed needs to be equal to size of digest");
        }
        this.f85390c = bArr;
        this.f85391d = bArr2;
    }
}

package org.bouncycastle.crypto.tls;

import java.io.IOException;
import java.security.SecureRandom;

/* JADX INFO: loaded from: classes8.dex */
public class f0 implements g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected n0 f85122a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected byte[] f85123b = new byte[256];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected boolean f85124c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected boolean f85125d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected org.bouncycastle.crypto.c f85126e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected org.bouncycastle.crypto.c f85127f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected v0 f85128g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected v0 f85129h;

    public f0(n0 n0Var, org.bouncycastle.crypto.c cVar, org.bouncycastle.crypto.c cVar2, org.bouncycastle.crypto.g gVar, org.bouncycastle.crypto.g gVar2, int i11) throws IOException {
        byte[] bArrS;
        byte[] bArrS2;
        vi0.h0 h0Var;
        vi0.h0 h0Var2;
        this.f85122a = n0Var;
        n0Var.d().c(this.f85123b);
        this.f85124c = i1.M(n0Var);
        this.f85125d = n0Var.e().f85256n;
        int iG = (i11 * 2) + gVar.g() + gVar2.g();
        int blockSize = this.f85124c ? iG : iG + cVar.getBlockSize() + cVar2.getBlockSize();
        byte[] bArrD = i1.d(n0Var, blockSize);
        v0 v0Var = new v0(n0Var, gVar, bArrD, 0, gVar.g());
        int iG2 = gVar.g() + 0;
        v0 v0Var2 = new v0(n0Var, gVar2, bArrD, iG2, gVar2.g());
        int iG3 = iG2 + gVar2.g();
        vi0.g0 g0Var = new vi0.g0(bArrD, iG3, i11);
        int i12 = iG3 + i11;
        vi0.g0 g0Var2 = new vi0.g0(bArrD, i12, i11);
        int blockSize2 = i12 + i11;
        if (this.f85124c) {
            bArrS = new byte[cVar.getBlockSize()];
            bArrS2 = new byte[cVar2.getBlockSize()];
        } else {
            bArrS = org.bouncycastle.util.a.s(bArrD, blockSize2, cVar.getBlockSize() + blockSize2);
            int blockSize3 = blockSize2 + cVar.getBlockSize();
            bArrS2 = org.bouncycastle.util.a.s(bArrD, blockSize3, cVar2.getBlockSize() + blockSize3);
            blockSize2 = blockSize3 + cVar2.getBlockSize();
        }
        if (blockSize2 != blockSize) {
            throw new TlsFatalAlert((short) 80);
        }
        if (n0Var.isServer()) {
            this.f85128g = v0Var2;
            this.f85129h = v0Var;
            this.f85126e = cVar2;
            this.f85127f = cVar;
            h0Var = new vi0.h0(g0Var2, bArrS2);
            h0Var2 = new vi0.h0(g0Var, bArrS);
        } else {
            this.f85128g = v0Var;
            this.f85129h = v0Var2;
            this.f85126e = cVar;
            this.f85127f = cVar2;
            h0Var = new vi0.h0(g0Var, bArrS);
            h0Var2 = new vi0.h0(g0Var2, bArrS2);
        }
        this.f85126e.a(true, h0Var);
        this.f85127f.a(false, h0Var2);
    }

    @Override // org.bouncycastle.crypto.tls.g0
    public byte[] a(long j11, short s11, byte[] bArr, int i11, int i12) throws IOException {
        int i13;
        byte[] bArr2;
        int i14 = i11;
        int blockSize = this.f85127f.getBlockSize();
        int iD = this.f85129h.d();
        int iMax = this.f85125d ? blockSize + iD : Math.max(blockSize, iD + 1);
        if (this.f85124c) {
            iMax += blockSize;
        }
        if (i12 < iMax) {
            throw new TlsFatalAlert((short) 50);
        }
        boolean z11 = this.f85125d;
        int i15 = z11 ? i12 - iD : i12;
        if (i15 % blockSize != 0) {
            throw new TlsFatalAlert((short) 21);
        }
        if (z11) {
            int i16 = i14 + i12;
            if (!org.bouncycastle.util.a.o(this.f85129h.a(j11, s11, bArr, i11, i12 - iD), org.bouncycastle.util.a.s(bArr, i16 - iD, i16))) {
                throw new TlsFatalAlert((short) 20);
            }
        }
        if (this.f85124c) {
            this.f85127f.a(false, new vi0.h0(null, bArr, i14, blockSize));
            i14 += blockSize;
            i15 -= blockSize;
        }
        int i17 = i14;
        int i18 = i15;
        for (int i19 = 0; i19 < i18; i19 += blockSize) {
            int i21 = i17 + i19;
            this.f85127f.d(bArr, i21, bArr, i21);
        }
        int iC = c(bArr, i17, i18, blockSize, this.f85125d ? 0 : iD);
        boolean z12 = iC == 0;
        int i22 = i18 - iC;
        if (this.f85125d) {
            i13 = i17;
            bArr2 = bArr;
        } else {
            i22 -= iD;
            int i23 = i17 + i22;
            i13 = i17;
            bArr2 = bArr;
            z12 |= !org.bouncycastle.util.a.o(this.f85129h.b(j11, s11, bArr, i17, i22, i18 - iD, this.f85123b), org.bouncycastle.util.a.s(bArr, i23, i23 + iD));
        }
        if (z12) {
            throw new TlsFatalAlert((short) 20);
        }
        return org.bouncycastle.util.a.s(bArr2, i13, i13 + i22);
    }

    @Override // org.bouncycastle.crypto.tls.g0
    public byte[] b(long j11, short s11, byte[] bArr, int i11, int i12) {
        byte[] bArr2;
        int i13;
        int i14;
        int blockSize = this.f85126e.getBlockSize();
        int iD = this.f85128g.d();
        w wVarB = this.f85122a.b();
        boolean z11 = this.f85125d;
        int iD2 = (blockSize - 1) - ((!z11 ? i12 + iD : i12) % blockSize);
        if ((z11 || !this.f85122a.e().f85255m) && !wVarB.g() && !wVarB.i()) {
            iD2 += d(this.f85122a.c(), (255 - iD2) / blockSize) * blockSize;
        }
        int i15 = iD2;
        int i16 = iD + i12 + i15 + 1;
        boolean z12 = this.f85124c;
        if (z12) {
            i16 += blockSize;
        }
        byte[] bArr3 = new byte[i16];
        if (z12) {
            byte[] bArr4 = new byte[blockSize];
            this.f85122a.d().c(bArr4);
            this.f85126e.a(true, new vi0.h0(null, bArr4));
            System.arraycopy(bArr4, 0, bArr3, 0, blockSize);
            bArr2 = bArr;
            i13 = i11;
            i14 = blockSize + 0;
        } else {
            bArr2 = bArr;
            i13 = i11;
            i14 = 0;
        }
        System.arraycopy(bArr2, i13, bArr3, i14, i12);
        int length = i14 + i12;
        if (!this.f85125d) {
            byte[] bArrA = this.f85128g.a(j11, s11, bArr, i11, i12);
            System.arraycopy(bArrA, 0, bArr3, length, bArrA.length);
            length += bArrA.length;
        }
        int i17 = length;
        int i18 = 0;
        while (i18 <= i15) {
            bArr3[i17] = (byte) i15;
            i18++;
            i17++;
        }
        while (i14 < i17) {
            this.f85126e.d(bArr3, i14, bArr3, i14);
            i14 += blockSize;
        }
        if (!this.f85125d) {
            return bArr3;
        }
        byte[] bArrA2 = this.f85128g.a(j11, s11, bArr3, 0, i17);
        System.arraycopy(bArrA2, 0, bArr3, i17, bArrA2.length);
        return bArr3;
    }

    protected int c(byte[] bArr, int i11, int i12, int i13, int i14) {
        byte b11;
        int i15;
        int i16 = i11 + i12;
        byte b12 = bArr[i16 - 1];
        int i17 = (b12 & 255) + 1;
        if ((!i1.J(this.f85122a) || i17 <= i13) && i14 + i17 <= i12) {
            int i18 = i16 - i17;
            b11 = 0;
            while (true) {
                int i19 = i18 + 1;
                b11 = (byte) ((bArr[i18] ^ b12) | b11);
                if (i19 >= i16) {
                    break;
                }
                i18 = i19;
            }
            i15 = i17;
            if (b11 != 0) {
                i17 = 0;
            }
        } else {
            i15 = 0;
            b11 = 0;
            i17 = 0;
        }
        byte[] bArr2 = this.f85123b;
        while (i15 < 256) {
            b11 = (byte) ((bArr2[i15] ^ b12) | b11);
            i15++;
        }
        bArr2[0] = (byte) (bArr2[0] ^ b11);
        return i17;
    }

    protected int d(SecureRandom secureRandom, int i11) {
        return Math.min(e(secureRandom.nextInt()), i11);
    }

    protected int e(int i11) {
        if (i11 == 0) {
            return 32;
        }
        int i12 = 0;
        while ((i11 & 1) == 0) {
            i12++;
            i11 >>= 1;
        }
        return i12;
    }
}

package org.bouncycastle.crypto.tls;

import java.io.IOException;

/* JADX INFO: loaded from: classes8.dex */
public class d0 implements g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected n0 f85087a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected int f85088b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected int f85089c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected si0.a f85090d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected si0.a f85091e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected byte[] f85092f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected byte[] f85093g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected int f85094h;

    public d0(n0 n0Var, si0.a aVar, si0.a aVar2, int i11, int i12) throws IOException {
        this(n0Var, aVar, aVar2, i11, i12, 1);
    }

    @Override // org.bouncycastle.crypto.tls.g0
    public byte[] a(long j11, short s11, byte[] bArr, int i11, int i12) throws IOException {
        if (d(i12) < 0) {
            throw new TlsFatalAlert((short) 50);
        }
        byte[] bArr2 = this.f85093g;
        int length = bArr2.length + this.f85089c;
        byte[] bArr3 = new byte[length];
        int i13 = this.f85094h;
        if (i13 == 1) {
            System.arraycopy(bArr2, 0, bArr3, 0, bArr2.length);
            int i14 = this.f85089c;
            System.arraycopy(bArr, i11, bArr3, length - i14, i14);
        } else {
            if (i13 != 2) {
                throw new TlsFatalAlert((short) 80);
            }
            i1.B0(j11, bArr3, length - 8);
            int i15 = 0;
            while (true) {
                byte[] bArr4 = this.f85093g;
                if (i15 >= bArr4.length) {
                    break;
                }
                bArr3[i15] = (byte) (bArr4[i15] ^ bArr3[i15]);
                i15++;
            }
        }
        int i16 = this.f85089c;
        int i17 = i11 + i16;
        int i18 = i12 - i16;
        int iB = this.f85091e.b(i18);
        byte[] bArr5 = new byte[iB];
        try {
            this.f85091e.a(false, new vi0.a(null, this.f85088b * 8, bArr3, c(j11, s11, iB)));
            int iC = this.f85091e.c(bArr, i17, i18, bArr5, 0) + 0;
            if (iC + this.f85091e.doFinal(bArr5, iC) == iB) {
                return bArr5;
            }
            throw new TlsFatalAlert((short) 80);
        } catch (Exception e11) {
            throw new TlsFatalAlert((short) 20, e11);
        }
    }

    @Override // org.bouncycastle.crypto.tls.g0
    public byte[] b(long j11, short s11, byte[] bArr, int i11, int i12) throws IOException {
        byte[] bArr2 = this.f85092f;
        int length = bArr2.length + this.f85089c;
        byte[] bArr3 = new byte[length];
        int i13 = this.f85094h;
        if (i13 == 1) {
            System.arraycopy(bArr2, 0, bArr3, 0, bArr2.length);
            i1.B0(j11, bArr3, this.f85092f.length);
        } else {
            if (i13 != 2) {
                throw new TlsFatalAlert((short) 80);
            }
            i1.B0(j11, bArr3, length - 8);
            int i14 = 0;
            while (true) {
                byte[] bArr4 = this.f85092f;
                if (i14 >= bArr4.length) {
                    break;
                }
                bArr3[i14] = (byte) (bArr4[i14] ^ bArr3[i14]);
                i14++;
            }
        }
        int iB = this.f85090d.b(i12);
        int i15 = this.f85089c;
        int i16 = i15 + iB;
        byte[] bArr5 = new byte[i16];
        if (i15 != 0) {
            System.arraycopy(bArr3, length - i15, bArr5, 0, i15);
        }
        int i17 = this.f85089c;
        try {
            this.f85090d.a(true, new vi0.a(null, this.f85088b * 8, bArr3, c(j11, s11, i12)));
            int iC = i17 + this.f85090d.c(bArr, i11, i12, bArr5, i17);
            if (iC + this.f85090d.doFinal(bArr5, iC) == i16) {
                return bArr5;
            }
            throw new TlsFatalAlert((short) 80);
        } catch (Exception e11) {
            throw new TlsFatalAlert((short) 80, e11);
        }
    }

    protected byte[] c(long j11, short s11, int i11) throws IOException {
        byte[] bArr = new byte[13];
        i1.B0(j11, bArr, 0);
        i1.F0(s11, bArr, 8);
        i1.L0(this.f85087a.b(), bArr, 9);
        i1.u0(i11, bArr, 11);
        return bArr;
    }

    public int d(int i11) {
        return (i11 - this.f85088b) - this.f85089c;
    }

    d0(n0 n0Var, si0.a aVar, si0.a aVar2, int i11, int i12, int i13) throws IOException {
        int i14;
        if (!i1.O(n0Var)) {
            throw new TlsFatalAlert((short) 80);
        }
        this.f85094h = i13;
        if (i13 == 1) {
            this.f85089c = 8;
            i14 = 4;
        } else {
            if (i13 != 2) {
                throw new TlsFatalAlert((short) 80);
            }
            this.f85089c = 0;
            i14 = 12;
        }
        this.f85087a = n0Var;
        this.f85088b = i12;
        int i15 = (i11 * 2) + (i14 * 2);
        byte[] bArrD = i1.d(n0Var, i15);
        vi0.g0 g0Var = new vi0.g0(bArrD, 0, i11);
        int i16 = i11 + 0;
        vi0.g0 g0Var2 = new vi0.g0(bArrD, i16, i11);
        int i17 = i16 + i11;
        int i18 = i17 + i14;
        byte[] bArrS = org.bouncycastle.util.a.s(bArrD, i17, i18);
        int i19 = i18 + i14;
        byte[] bArrS2 = org.bouncycastle.util.a.s(bArrD, i18, i19);
        if (i19 != i15) {
            throw new TlsFatalAlert((short) 80);
        }
        if (n0Var.isServer()) {
            this.f85090d = aVar2;
            this.f85091e = aVar;
            this.f85092f = bArrS2;
            this.f85093g = bArrS;
            g0Var2 = g0Var;
            g0Var = g0Var2;
        } else {
            this.f85090d = aVar;
            this.f85091e = aVar2;
            this.f85092f = bArrS;
            this.f85093g = bArrS2;
        }
        byte[] bArr = new byte[i14 + this.f85089c];
        int i21 = i12 * 8;
        this.f85090d.a(true, new vi0.a(g0Var, i21, bArr));
        this.f85091e.a(false, new vi0.a(g0Var2, i21, bArr));
    }
}

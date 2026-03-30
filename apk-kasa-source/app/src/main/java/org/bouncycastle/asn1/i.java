package org.bouncycastle.asn1;

import androidx.databinding.library.baseAdapters.BR;
import java.io.ByteArrayInputStream;
import java.io.EOFException;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes8.dex */
public class i extends FilterInputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f84916a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f84917b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final byte[][] f84918c;

    public i(InputStream inputStream) {
        this(inputStream, z1.c(inputStream));
    }

    static ASN1Primitive d(int i11, s1 s1Var, byte[][] bArr) throws IOException {
        if (i11 == 10) {
            return f.n(g(s1Var, bArr));
        }
        if (i11 == 12) {
            return new g1(s1Var.c());
        }
        if (i11 == 30) {
            return new k0(e(s1Var));
        }
        switch (i11) {
            case 1:
                return c.n(g(s1Var, bArr));
            case 2:
                return new j(s1Var.c(), false);
            case 3:
                return b.o(s1Var.a(), s1Var);
            case 4:
                return new v0(s1Var.c());
            case 5:
                return t0.f84956a;
            case 6:
                return m.p(g(s1Var, bArr));
            default:
                switch (i11) {
                    case 18:
                        return new u0(s1Var.c());
                    case 19:
                        return new y0(s1Var.c());
                    case 20:
                        return new d1(s1Var.c());
                    case 21:
                        return new i1(s1Var.c());
                    case 22:
                        return new s0(s1Var.c());
                    case 23:
                        return new x(s1Var.c());
                    case 24:
                        return new h(s1Var.c());
                    case 25:
                        return new r0(s1Var.c());
                    case 26:
                        return new j1(s1Var.c());
                    case 27:
                        return new p0(s1Var.c());
                    case 28:
                        return new h1(s1Var.c());
                    default:
                        throw new IOException("unknown tag " + i11 + " encountered");
                }
        }
    }

    private static char[] e(s1 s1Var) throws IOException {
        int i11;
        int iA = s1Var.a() / 2;
        char[] cArr = new char[iA];
        for (int i12 = 0; i12 < iA; i12++) {
            int i13 = s1Var.read();
            if (i13 < 0 || (i11 = s1Var.read()) < 0) {
                break;
            }
            cArr[i12] = (char) ((i13 << 8) | (i11 & 255));
        }
        return cArr;
    }

    private static byte[] g(s1 s1Var, byte[][] bArr) throws IOException {
        int iA = s1Var.a();
        if (s1Var.a() >= bArr.length) {
            return s1Var.c();
        }
        byte[] bArr2 = bArr[iA];
        if (bArr2 == null) {
            bArr2 = new byte[iA];
            bArr[iA] = bArr2;
        }
        hk0.b.c(s1Var, bArr2);
        return bArr2;
    }

    static int k(InputStream inputStream, int i11) throws IOException {
        int i12 = inputStream.read();
        if (i12 < 0) {
            throw new EOFException("EOF found when length expected");
        }
        if (i12 == 128) {
            return -1;
        }
        if (i12 <= 127) {
            return i12;
        }
        int i13 = i12 & BR.liveTagVisible;
        if (i13 > 4) {
            throw new IOException("DER length more than 4 bytes: " + i13);
        }
        int i14 = 0;
        for (int i15 = 0; i15 < i13; i15++) {
            int i16 = inputStream.read();
            if (i16 < 0) {
                throw new EOFException("EOF found reading length");
            }
            i14 = (i14 << 8) + i16;
        }
        if (i14 < 0) {
            throw new IOException("corrupted stream - negative length found");
        }
        if (i14 < i11) {
            return i14;
        }
        throw new IOException("corrupted stream - out of bounds length found");
    }

    static int m(InputStream inputStream, int i11) throws IOException {
        int i12 = i11 & 31;
        if (i12 != 31) {
            return i12;
        }
        int i13 = inputStream.read();
        if ((i13 & BR.liveTagVisible) == 0) {
            throw new IOException("corrupted stream - invalid high tag number found");
        }
        int i14 = 0;
        while (i13 >= 0 && (i13 & 128) != 0) {
            i14 = ((i13 & BR.liveTagVisible) | i14) << 7;
            i13 = inputStream.read();
        }
        if (i13 >= 0) {
            return i14 | (i13 & BR.liveTagVisible);
        }
        throw new EOFException("EOF found inside tag value.");
    }

    e a(s1 s1Var) throws IOException {
        return new i(s1Var).b();
    }

    e b() throws IOException {
        e eVar = new e();
        while (true) {
            ASN1Primitive aSN1PrimitiveL = l();
            if (aSN1PrimitiveL == null) {
                return eVar;
            }
            eVar.a(aSN1PrimitiveL);
        }
    }

    protected ASN1Primitive c(int i11, int i12, int i13) throws IOException {
        boolean z11 = (i11 & 32) != 0;
        s1 s1Var = new s1(this, i13);
        if ((i11 & 64) != 0) {
            return new k1(z11, i12, s1Var.c());
        }
        if ((i11 & 128) != 0) {
            return new u(s1Var).c(z11, i12);
        }
        if (!z11) {
            return d(i12, s1Var, this.f84918c);
        }
        if (i12 == 4) {
            e eVarA = a(s1Var);
            int iC = eVarA.c();
            n[] nVarArr = new n[iC];
            for (int i14 = 0; i14 != iC; i14++) {
                nVarArr[i14] = (n) eVarA.b(i14);
            }
            return new b0(nVarArr);
        }
        if (i12 == 8) {
            return new m1(a(s1Var));
        }
        if (i12 == 16) {
            return this.f84917b ? new w1(s1Var.c()) : o0.a(a(s1Var));
        }
        if (i12 == 17) {
            return o0.b(a(s1Var));
        }
        throw new IOException("unknown tag " + i12 + " encountered");
    }

    int i() {
        return this.f84916a;
    }

    protected int j() throws IOException {
        return k(this, this.f84916a);
    }

    public ASN1Primitive l() throws IOException {
        int i11 = read();
        if (i11 <= 0) {
            if (i11 != 0) {
                return null;
            }
            throw new IOException("unexpected end-of-contents marker");
        }
        int iM = m(this, i11);
        boolean z11 = (i11 & 32) != 0;
        int iJ = j();
        if (iJ >= 0) {
            try {
                return c(i11, iM, iJ);
            } catch (IllegalArgumentException e11) {
                throw new ASN1Exception("corrupted stream detected", e11);
            }
        }
        if (!z11) {
            throw new IOException("indefinite-length primitive encoding encountered");
        }
        u uVar = new u(new u1(this, this.f84916a), this.f84916a);
        if ((i11 & 64) != 0) {
            return new z(iM, uVar).a();
        }
        if ((i11 & 128) != 0) {
            return new i0(true, iM, uVar).a();
        }
        if (iM == 4) {
            return new c0(uVar).a();
        }
        if (iM == 8) {
            return new n0(uVar).a();
        }
        if (iM == 16) {
            return new e0(uVar).a();
        }
        if (iM == 17) {
            return new g0(uVar).a();
        }
        throw new IOException("unknown BER object encountered");
    }

    public i(InputStream inputStream, int i11) {
        this(inputStream, i11, false);
    }

    public i(InputStream inputStream, int i11, boolean z11) {
        super(inputStream);
        this.f84916a = i11;
        this.f84917b = z11;
        this.f84918c = new byte[11][];
    }

    public i(InputStream inputStream, boolean z11) {
        this(inputStream, z1.c(inputStream), z11);
    }

    public i(byte[] bArr) {
        this(new ByteArrayInputStream(bArr), bArr.length);
    }

    public i(byte[] bArr, boolean z11) {
        this(new ByteArrayInputStream(bArr), bArr.length, z11);
    }
}

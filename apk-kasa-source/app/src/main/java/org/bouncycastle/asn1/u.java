package org.bouncycastle.asn1;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes8.dex */
public class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InputStream f84958a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f84959b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final byte[][] f84960c;

    public u(InputStream inputStream) {
        this(inputStream, z1.c(inputStream));
    }

    private void e(boolean z11) {
        InputStream inputStream = this.f84958a;
        if (inputStream instanceof u1) {
            ((u1) inputStream).d(z11);
        }
    }

    ASN1Encodable a(int i11) throws IOException {
        if (i11 == 4) {
            return new c0(this);
        }
        if (i11 == 8) {
            return new n0(this);
        }
        if (i11 == 16) {
            return new e0(this);
        }
        if (i11 == 17) {
            return new g0(this);
        }
        throw new ASN1Exception("unknown BER object encountered: 0x" + Integer.toHexString(i11));
    }

    public ASN1Encodable b() throws IOException {
        int i11 = this.f84958a.read();
        if (i11 == -1) {
            return null;
        }
        e(false);
        int iM = i.m(this.f84958a, i11);
        boolean z11 = (i11 & 32) != 0;
        int iK = i.k(this.f84958a, this.f84959b);
        if (iK < 0) {
            if (!z11) {
                throw new IOException("indefinite-length primitive encoding encountered");
            }
            u uVar = new u(new u1(this.f84958a, this.f84959b), this.f84959b);
            return (i11 & 64) != 0 ? new z(iM, uVar) : (i11 & 128) != 0 ? new i0(true, iM, uVar) : uVar.a(iM);
        }
        s1 s1Var = new s1(this.f84958a, iK);
        if ((i11 & 64) != 0) {
            return new k1(z11, iM, s1Var.c());
        }
        if ((i11 & 128) != 0) {
            return new i0(z11, iM, new u(s1Var));
        }
        if (!z11) {
            if (iM == 4) {
                return new w0(s1Var);
            }
            try {
                return i.d(iM, s1Var, this.f84960c);
            } catch (IllegalArgumentException e11) {
                throw new ASN1Exception("corrupted stream detected", e11);
            }
        }
        if (iM == 4) {
            return new c0(new u(s1Var));
        }
        if (iM == 8) {
            return new n0(new u(s1Var));
        }
        if (iM == 16) {
            return new a1(new u(s1Var));
        }
        if (iM == 17) {
            return new c1(new u(s1Var));
        }
        throw new IOException("unknown tag " + iM + " encountered");
    }

    ASN1Primitive c(boolean z11, int i11) throws IOException {
        if (!z11) {
            return new e1(false, i11, new v0(((s1) this.f84958a).c()));
        }
        e eVarD = d();
        return this.f84958a instanceof u1 ? eVarD.c() == 1 ? new h0(true, i11, eVarD.b(0)) : new h0(false, i11, a0.a(eVarD)) : eVarD.c() == 1 ? new e1(true, i11, eVarD.b(0)) : new e1(false, i11, o0.a(eVarD));
    }

    e d() throws IOException {
        e eVar = new e();
        while (true) {
            ASN1Encodable aSN1EncodableB = b();
            if (aSN1EncodableB == null) {
                return eVar;
            }
            eVar.a(aSN1EncodableB instanceof t1 ? ((t1) aSN1EncodableB).a() : aSN1EncodableB.c());
        }
    }

    public u(InputStream inputStream, int i11) {
        this.f84958a = inputStream;
        this.f84959b = i11;
        this.f84960c = new byte[11][];
    }
}

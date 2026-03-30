package org.bouncycastle.asn1;

import java.io.IOException;

/* JADX INFO: loaded from: classes8.dex */
public class l0 extends b {
    public l0(ASN1Encodable aSN1Encodable) throws IOException {
        super(aSN1Encodable.c().f("DER"), 0);
    }

    static l0 s(byte[] bArr) {
        if (bArr.length < 1) {
            throw new IllegalArgumentException("truncated BIT STRING detected");
        }
        byte b11 = bArr[0];
        int length = bArr.length - 1;
        byte[] bArr2 = new byte[length];
        if (length != 0) {
            System.arraycopy(bArr, 1, bArr2, 0, bArr.length - 1);
        }
        return new l0(bArr2, b11);
    }

    public static l0 t(Object obj) {
        if (obj == null || (obj instanceof l0)) {
            return (l0) obj;
        }
        if (obj instanceof l1) {
            l1 l1Var = (l1) obj;
            return new l0(l1Var.f84862a, l1Var.f84863b);
        }
        if (!(obj instanceof byte[])) {
            throw new IllegalArgumentException("illegal object in getInstance: " + obj.getClass().getName());
        }
        try {
            return (l0) ASN1Primitive.j((byte[]) obj);
        } catch (Exception e11) {
            throw new IllegalArgumentException("encoding error in getInstance: " + e11.toString());
        }
    }

    public static l0 u(w wVar, boolean z11) {
        ASN1Primitive aSN1PrimitiveP = wVar.p();
        return (z11 || (aSN1PrimitiveP instanceof l0)) ? t(aSN1PrimitiveP) : s(((n) aSN1PrimitiveP).p());
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    void h(p pVar) throws IOException {
        byte[] bArrN = b.n(this.f84862a, this.f84863b);
        int length = bArrN.length + 1;
        byte[] bArr = new byte[length];
        bArr[0] = (byte) r();
        System.arraycopy(bArrN, 0, bArr, 1, length - 1);
        pVar.g(3, bArr);
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    int i() {
        return z1.a(this.f84862a.length + 1) + 1 + this.f84862a.length + 1;
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    boolean k() {
        return false;
    }

    public l0(byte[] bArr) {
        this(bArr, 0);
    }

    public l0(byte[] bArr, int i11) {
        super(bArr, i11);
    }
}

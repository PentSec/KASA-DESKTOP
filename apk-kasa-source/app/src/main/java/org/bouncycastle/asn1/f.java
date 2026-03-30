package org.bouncycastle.asn1;

import java.io.IOException;
import java.math.BigInteger;

/* JADX INFO: loaded from: classes8.dex */
public class f extends ASN1Primitive {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static f[] f84904b = new f[12];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f84905a;

    public f(byte[] bArr) {
        if (!org.bouncycastle.util.g.c("org.bouncycastle.asn1.allow_unsafe_integer") && j.r(bArr)) {
            throw new IllegalArgumentException("malformed enumerated");
        }
        this.f84905a = org.bouncycastle.util.a.g(bArr);
    }

    static f n(byte[] bArr) {
        if (bArr.length > 1) {
            return new f(bArr);
        }
        if (bArr.length == 0) {
            throw new IllegalArgumentException("ENUMERATED has zero length");
        }
        int i11 = bArr[0] & 255;
        f[] fVarArr = f84904b;
        if (i11 >= fVarArr.length) {
            return new f(org.bouncycastle.util.a.g(bArr));
        }
        f fVar = fVarArr[i11];
        if (fVar != null) {
            return fVar;
        }
        f fVar2 = new f(org.bouncycastle.util.a.g(bArr));
        fVarArr[i11] = fVar2;
        return fVar2;
    }

    public static f o(Object obj) {
        if (obj == null || (obj instanceof f)) {
            return (f) obj;
        }
        if (!(obj instanceof byte[])) {
            throw new IllegalArgumentException("illegal object in getInstance: " + obj.getClass().getName());
        }
        try {
            return (f) ASN1Primitive.j((byte[]) obj);
        } catch (Exception e11) {
            throw new IllegalArgumentException("encoding error in getInstance: " + e11.toString());
        }
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    boolean g(ASN1Primitive aSN1Primitive) {
        if (aSN1Primitive instanceof f) {
            return org.bouncycastle.util.a.c(this.f84905a, ((f) aSN1Primitive).f84905a);
        }
        return false;
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    void h(p pVar) throws IOException {
        pVar.g(10, this.f84905a);
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive, org.bouncycastle.asn1.l
    public int hashCode() {
        return org.bouncycastle.util.a.w(this.f84905a);
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    int i() {
        return z1.a(this.f84905a.length) + 1 + this.f84905a.length;
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    boolean k() {
        return false;
    }

    public BigInteger p() {
        return new BigInteger(this.f84905a);
    }
}

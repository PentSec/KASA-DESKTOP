package org.bouncycastle.asn1;

import java.io.IOException;

/* JADX INFO: loaded from: classes8.dex */
public class g1 extends ASN1Primitive implements v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f84912a;

    public g1(String str) {
        this.f84912a = org.bouncycastle.util.i.h(str);
    }

    public static g1 n(Object obj) {
        if (obj == null || (obj instanceof g1)) {
            return (g1) obj;
        }
        if (!(obj instanceof byte[])) {
            throw new IllegalArgumentException("illegal object in getInstance: " + obj.getClass().getName());
        }
        try {
            return (g1) ASN1Primitive.j((byte[]) obj);
        } catch (Exception e11) {
            throw new IllegalArgumentException("encoding error in getInstance: " + e11.toString());
        }
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    boolean g(ASN1Primitive aSN1Primitive) {
        if (aSN1Primitive instanceof g1) {
            return org.bouncycastle.util.a.c(this.f84912a, ((g1) aSN1Primitive).f84912a);
        }
        return false;
    }

    @Override // org.bouncycastle.asn1.v
    public String getString() {
        return org.bouncycastle.util.i.c(this.f84912a);
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    void h(p pVar) throws IOException {
        pVar.g(12, this.f84912a);
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive, org.bouncycastle.asn1.l
    public int hashCode() {
        return org.bouncycastle.util.a.w(this.f84912a);
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    int i() throws IOException {
        return z1.a(this.f84912a.length) + 1 + this.f84912a.length;
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    boolean k() {
        return false;
    }

    public String toString() {
        return getString();
    }

    g1(byte[] bArr) {
        this.f84912a = bArr;
    }
}

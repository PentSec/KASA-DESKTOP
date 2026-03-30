package org.bouncycastle.asn1;

import java.io.IOException;

/* JADX INFO: loaded from: classes8.dex */
public class d1 extends ASN1Primitive implements v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private byte[] f84876a;

    public d1(byte[] bArr) {
        this.f84876a = org.bouncycastle.util.a.g(bArr);
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    boolean g(ASN1Primitive aSN1Primitive) {
        if (aSN1Primitive instanceof d1) {
            return org.bouncycastle.util.a.c(this.f84876a, ((d1) aSN1Primitive).f84876a);
        }
        return false;
    }

    @Override // org.bouncycastle.asn1.v
    public String getString() {
        return org.bouncycastle.util.i.b(this.f84876a);
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    void h(p pVar) throws IOException {
        pVar.g(20, this.f84876a);
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive, org.bouncycastle.asn1.l
    public int hashCode() {
        return org.bouncycastle.util.a.w(this.f84876a);
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    int i() {
        return z1.a(this.f84876a.length) + 1 + this.f84876a.length;
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    boolean k() {
        return false;
    }

    public String toString() {
        return getString();
    }
}

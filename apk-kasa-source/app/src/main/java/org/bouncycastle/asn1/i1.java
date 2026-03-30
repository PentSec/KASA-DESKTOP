package org.bouncycastle.asn1;

import java.io.IOException;

/* JADX INFO: loaded from: classes8.dex */
public class i1 extends ASN1Primitive implements v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f84922a;

    public i1(byte[] bArr) {
        this.f84922a = org.bouncycastle.util.a.g(bArr);
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    boolean g(ASN1Primitive aSN1Primitive) {
        if (aSN1Primitive instanceof i1) {
            return org.bouncycastle.util.a.c(this.f84922a, ((i1) aSN1Primitive).f84922a);
        }
        return false;
    }

    @Override // org.bouncycastle.asn1.v
    public String getString() {
        return org.bouncycastle.util.i.b(this.f84922a);
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    void h(p pVar) throws IOException {
        pVar.g(21, this.f84922a);
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive, org.bouncycastle.asn1.l
    public int hashCode() {
        return org.bouncycastle.util.a.w(this.f84922a);
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    int i() {
        return z1.a(this.f84922a.length) + 1 + this.f84922a.length;
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    boolean k() {
        return false;
    }
}

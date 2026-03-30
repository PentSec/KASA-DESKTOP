package org.bouncycastle.asn1;

/* JADX INFO: loaded from: classes8.dex */
public abstract class k extends ASN1Primitive {
    k() {
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    boolean g(ASN1Primitive aSN1Primitive) {
        return aSN1Primitive instanceof k;
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive, org.bouncycastle.asn1.l
    public int hashCode() {
        return -1;
    }

    public String toString() {
        return "NULL";
    }
}

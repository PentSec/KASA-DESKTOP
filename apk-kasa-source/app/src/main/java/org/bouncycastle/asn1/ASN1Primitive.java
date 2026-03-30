package org.bouncycastle.asn1;

import java.io.IOException;

/* JADX INFO: loaded from: classes8.dex */
public abstract class ASN1Primitive extends l {
    ASN1Primitive() {
    }

    public static ASN1Primitive j(byte[] bArr) throws IOException {
        i iVar = new i(bArr);
        try {
            ASN1Primitive aSN1PrimitiveL = iVar.l();
            if (iVar.available() == 0) {
                return aSN1PrimitiveL;
            }
            throw new IOException("Extra data detected in stream");
        } catch (ClassCastException unused) {
            throw new IOException("cannot recognise object in stream");
        }
    }

    @Override // org.bouncycastle.asn1.l
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ASN1Encodable) && g(((ASN1Encodable) obj).c());
    }

    abstract boolean g(ASN1Primitive aSN1Primitive);

    abstract void h(p pVar) throws IOException;

    @Override // org.bouncycastle.asn1.l
    public abstract int hashCode();

    abstract int i() throws IOException;

    abstract boolean k();

    @Override // org.bouncycastle.asn1.l, org.bouncycastle.asn1.ASN1Encodable
    public ASN1Primitive c() {
        return this;
    }

    ASN1Primitive l() {
        return this;
    }

    ASN1Primitive m() {
        return this;
    }
}

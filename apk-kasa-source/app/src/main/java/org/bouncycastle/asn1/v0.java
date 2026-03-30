package org.bouncycastle.asn1;

import java.io.IOException;

/* JADX INFO: loaded from: classes8.dex */
public class v0 extends n {
    public v0(ASN1Encodable aSN1Encodable) throws IOException {
        super(aSN1Encodable.c().f("DER"));
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    void h(p pVar) throws IOException {
        pVar.g(4, this.f84934a);
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    int i() {
        return z1.a(this.f84934a.length) + 1 + this.f84934a.length;
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    boolean k() {
        return false;
    }

    public v0(byte[] bArr) {
        super(bArr);
    }
}

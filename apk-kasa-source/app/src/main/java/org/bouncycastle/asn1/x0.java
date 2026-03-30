package org.bouncycastle.asn1;

import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes8.dex */
public class x0 extends p {
    public x0(OutputStream outputStream) {
        super(outputStream);
    }

    @Override // org.bouncycastle.asn1.p
    public void j(ASN1Encodable aSN1Encodable) throws IOException {
        if (aSN1Encodable == null) {
            throw new IOException("null object detected");
        }
        aSN1Encodable.c().l().h(this);
    }

    @Override // org.bouncycastle.asn1.p
    p a() {
        return this;
    }

    @Override // org.bouncycastle.asn1.p
    p b() {
        return this;
    }
}

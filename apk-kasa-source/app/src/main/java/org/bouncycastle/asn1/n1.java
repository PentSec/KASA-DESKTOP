package org.bouncycastle.asn1;

import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes8.dex */
public class n1 extends p {
    public n1(OutputStream outputStream) {
        super(outputStream);
    }

    @Override // org.bouncycastle.asn1.p
    public void j(ASN1Encodable aSN1Encodable) throws IOException {
        if (aSN1Encodable == null) {
            throw new IOException("null object detected");
        }
        aSN1Encodable.c().m().h(this);
    }
}

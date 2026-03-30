package org.bouncycastle.asn1;

import java.io.ByteArrayOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes8.dex */
public class y extends a {
    public y(int i11, e eVar) {
        super(true, i11, s(eVar));
    }

    private static byte[] s(e eVar) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        for (int i11 = 0; i11 != eVar.c(); i11++) {
            try {
                byteArrayOutputStream.write(((l) eVar.b(i11)).f("BER"));
            } catch (IOException e11) {
                throw new ASN1ParsingException("malformed object: " + e11, e11);
            }
        }
        return byteArrayOutputStream.toByteArray();
    }

    @Override // org.bouncycastle.asn1.a, org.bouncycastle.asn1.ASN1Primitive
    void h(p pVar) throws IOException {
        pVar.k(this.f84855a ? 96 : 64, this.f84856b);
        pVar.c(128);
        pVar.d(this.f84857c);
        pVar.c(0);
        pVar.c(0);
    }
}

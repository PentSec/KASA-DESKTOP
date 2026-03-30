package org.bouncycastle.asn1;

import java.io.IOException;
import java.util.Enumeration;

/* JADX INFO: loaded from: classes8.dex */
public class d0 extends q {
    public d0() {
    }

    public d0(ASN1Encodable aSN1Encodable) {
        super(aSN1Encodable);
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    void h(p pVar) throws IOException {
        pVar.c(48);
        pVar.c(128);
        Enumeration enumerationR = r();
        while (enumerationR.hasMoreElements()) {
            pVar.j((ASN1Encodable) enumerationR.nextElement());
        }
        pVar.c(0);
        pVar.c(0);
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    int i() throws IOException {
        Enumeration enumerationR = r();
        int i11 = 0;
        while (enumerationR.hasMoreElements()) {
            i11 += ((ASN1Encodable) enumerationR.nextElement()).c().i();
        }
        return i11 + 2 + 2;
    }

    public d0(e eVar) {
        super(eVar);
    }
}

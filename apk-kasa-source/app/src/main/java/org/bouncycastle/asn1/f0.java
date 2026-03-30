package org.bouncycastle.asn1;

import java.io.IOException;
import java.util.Enumeration;

/* JADX INFO: loaded from: classes8.dex */
public class f0 extends s {
    public f0() {
    }

    public f0(ASN1Encodable aSN1Encodable) {
        super(aSN1Encodable);
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    void h(p pVar) throws IOException {
        pVar.c(49);
        pVar.c(128);
        Enumeration enumerationS = s();
        while (enumerationS.hasMoreElements()) {
            pVar.j((ASN1Encodable) enumerationS.nextElement());
        }
        pVar.c(0);
        pVar.c(0);
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    int i() throws IOException {
        Enumeration enumerationS = s();
        int i11 = 0;
        while (enumerationS.hasMoreElements()) {
            i11 += ((ASN1Encodable) enumerationS.nextElement()).c().i();
        }
        return i11 + 2 + 2;
    }

    public f0(e eVar) {
        super(eVar, false);
    }

    public f0(ASN1Encodable[] aSN1EncodableArr) {
        super(aSN1EncodableArr, false);
    }
}

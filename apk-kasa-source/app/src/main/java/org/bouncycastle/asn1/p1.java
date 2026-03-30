package org.bouncycastle.asn1;

import java.io.IOException;
import java.util.Enumeration;

/* JADX INFO: loaded from: classes8.dex */
public class p1 extends s {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f84943c;

    public p1() {
        this.f84943c = -1;
    }

    private int x() throws IOException {
        if (this.f84943c < 0) {
            Enumeration enumerationS = s();
            int i11 = 0;
            while (enumerationS.hasMoreElements()) {
                i11 += ((ASN1Encodable) enumerationS.nextElement()).c().m().i();
            }
            this.f84943c = i11;
        }
        return this.f84943c;
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    void h(p pVar) throws IOException {
        p pVarB = pVar.b();
        int iX = x();
        pVar.c(49);
        pVar.i(iX);
        Enumeration enumerationS = s();
        while (enumerationS.hasMoreElements()) {
            pVarB.j((ASN1Encodable) enumerationS.nextElement());
        }
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    int i() throws IOException {
        int iX = x();
        return z1.a(iX) + 1 + iX;
    }

    public p1(ASN1Encodable aSN1Encodable) {
        super(aSN1Encodable);
        this.f84943c = -1;
    }

    public p1(e eVar) {
        super(eVar, false);
        this.f84943c = -1;
    }

    public p1(ASN1Encodable[] aSN1EncodableArr) {
        super(aSN1EncodableArr, false);
        this.f84943c = -1;
    }
}

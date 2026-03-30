package org.bouncycastle.asn1;

import java.io.IOException;
import java.util.Enumeration;

/* JADX INFO: loaded from: classes8.dex */
public class b1 extends s {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f84868c;

    public b1() {
        this.f84868c = -1;
    }

    private int x() throws IOException {
        if (this.f84868c < 0) {
            Enumeration enumerationS = s();
            int i11 = 0;
            while (enumerationS.hasMoreElements()) {
                i11 += ((ASN1Encodable) enumerationS.nextElement()).c().l().i();
            }
            this.f84868c = i11;
        }
        return this.f84868c;
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    void h(p pVar) throws IOException {
        p pVarA = pVar.a();
        int iX = x();
        pVar.c(49);
        pVar.i(iX);
        Enumeration enumerationS = s();
        while (enumerationS.hasMoreElements()) {
            pVarA.j((ASN1Encodable) enumerationS.nextElement());
        }
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    int i() throws IOException {
        int iX = x();
        return z1.a(iX) + 1 + iX;
    }

    public b1(ASN1Encodable aSN1Encodable) {
        super(aSN1Encodable);
        this.f84868c = -1;
    }

    public b1(e eVar) {
        super(eVar, true);
        this.f84868c = -1;
    }

    b1(e eVar, boolean z11) {
        super(eVar, z11);
        this.f84868c = -1;
    }

    public b1(ASN1Encodable[] aSN1EncodableArr) {
        super(aSN1EncodableArr, true);
        this.f84868c = -1;
    }
}

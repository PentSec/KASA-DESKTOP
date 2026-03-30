package org.bouncycastle.asn1;

import java.io.IOException;
import java.util.Enumeration;

/* JADX INFO: loaded from: classes8.dex */
public class z0 extends q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f84982b;

    public z0() {
        this.f84982b = -1;
    }

    private int t() throws IOException {
        if (this.f84982b < 0) {
            Enumeration enumerationR = r();
            int i11 = 0;
            while (enumerationR.hasMoreElements()) {
                i11 += ((ASN1Encodable) enumerationR.nextElement()).c().l().i();
            }
            this.f84982b = i11;
        }
        return this.f84982b;
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    void h(p pVar) throws IOException {
        p pVarA = pVar.a();
        int iT = t();
        pVar.c(48);
        pVar.i(iT);
        Enumeration enumerationR = r();
        while (enumerationR.hasMoreElements()) {
            pVarA.j((ASN1Encodable) enumerationR.nextElement());
        }
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    int i() throws IOException {
        int iT = t();
        return z1.a(iT) + 1 + iT;
    }

    public z0(e eVar) {
        super(eVar);
        this.f84982b = -1;
    }

    public z0(ASN1Encodable[] aSN1EncodableArr) {
        super(aSN1EncodableArr);
        this.f84982b = -1;
    }
}

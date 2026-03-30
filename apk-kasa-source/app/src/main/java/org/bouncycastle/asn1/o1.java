package org.bouncycastle.asn1;

import java.io.IOException;
import java.util.Enumeration;

/* JADX INFO: loaded from: classes8.dex */
public class o1 extends q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f84938b;

    public o1() {
        this.f84938b = -1;
    }

    private int t() throws IOException {
        if (this.f84938b < 0) {
            Enumeration enumerationR = r();
            int i11 = 0;
            while (enumerationR.hasMoreElements()) {
                i11 += ((ASN1Encodable) enumerationR.nextElement()).c().m().i();
            }
            this.f84938b = i11;
        }
        return this.f84938b;
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    void h(p pVar) throws IOException {
        p pVarB = pVar.b();
        int iT = t();
        pVar.c(48);
        pVar.i(iT);
        Enumeration enumerationR = r();
        while (enumerationR.hasMoreElements()) {
            pVarB.j((ASN1Encodable) enumerationR.nextElement());
        }
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    int i() throws IOException {
        int iT = t();
        return z1.a(iT) + 1 + iT;
    }

    public o1(ASN1Encodable aSN1Encodable) {
        super(aSN1Encodable);
        this.f84938b = -1;
    }

    public o1(e eVar) {
        super(eVar);
        this.f84938b = -1;
    }
}

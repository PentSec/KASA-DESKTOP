package ii0;

import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.e1;
import org.bouncycastle.asn1.z0;

/* JADX INFO: loaded from: classes8.dex */
public class a0 extends org.bouncycastle.asn1.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    p f78364a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    r f78365b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    u f78366c;

    public a0(org.bouncycastle.asn1.q qVar) {
        int i11;
        if (qVar.size() > 3) {
            throw new IllegalArgumentException("Bad sequence size: " + qVar.size());
        }
        if (qVar.q(0) instanceof org.bouncycastle.asn1.w) {
            i11 = 0;
        } else {
            this.f78364a = p.g(qVar.q(0));
            i11 = 1;
        }
        while (i11 != qVar.size()) {
            org.bouncycastle.asn1.w wVarN = org.bouncycastle.asn1.w.n(qVar.q(i11));
            if (wVarN.q() == 0) {
                this.f78365b = r.h(wVarN, false);
            } else {
                if (wVarN.q() != 1) {
                    throw new IllegalArgumentException("Bad tag number: " + wVarN.q());
                }
                this.f78366c = u.h(wVarN, false);
            }
            i11++;
        }
    }

    public static a0 g(Object obj) {
        if (obj instanceof a0) {
            return (a0) obj;
        }
        if (obj != null) {
            return new a0(org.bouncycastle.asn1.q.n(obj));
        }
        return null;
    }

    public static a0 h(org.bouncycastle.asn1.w wVar, boolean z11) {
        return g(org.bouncycastle.asn1.q.o(wVar, z11));
    }

    @Override // org.bouncycastle.asn1.l, org.bouncycastle.asn1.ASN1Encodable
    public ASN1Primitive c() {
        org.bouncycastle.asn1.e eVar = new org.bouncycastle.asn1.e();
        p pVar = this.f78364a;
        if (pVar != null) {
            eVar.a(pVar);
        }
        if (this.f78365b != null) {
            eVar.a(new e1(false, 0, this.f78365b));
        }
        if (this.f78366c != null) {
            eVar.a(new e1(false, 1, this.f78366c));
        }
        return new z0(eVar);
    }
}

package ai0;

import ii0.w;
import java.util.Enumeration;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.e1;
import org.bouncycastle.asn1.q;
import org.bouncycastle.asn1.s;
import org.bouncycastle.asn1.z0;

/* JADX INFO: loaded from: classes8.dex */
public class c extends org.bouncycastle.asn1.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    org.bouncycastle.asn1.j f507a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    gi0.c f508b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    w f509c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    s f510d;

    public c(q qVar) {
        this.f507a = new org.bouncycastle.asn1.j(0L);
        this.f510d = null;
        this.f507a = (org.bouncycastle.asn1.j) qVar.q(0);
        this.f508b = gi0.c.i(qVar.q(1));
        this.f509c = w.i(qVar.q(2));
        if (qVar.size() > 3) {
            this.f510d = s.p((org.bouncycastle.asn1.w) qVar.q(3), false);
        }
        h(this.f510d);
        if (this.f508b == null || this.f507a == null || this.f509c == null) {
            throw new IllegalArgumentException("Not all mandatory fields set in CertificationRequestInfo generator.");
        }
    }

    public static c g(Object obj) {
        if (obj instanceof c) {
            return (c) obj;
        }
        if (obj != null) {
            return new c(q.n(obj));
        }
        return null;
    }

    private static void h(s sVar) {
        if (sVar == null) {
            return;
        }
        Enumeration enumerationS = sVar.s();
        while (enumerationS.hasMoreElements()) {
            a aVarI = a.i(enumerationS.nextElement());
            if (aVarI.g().equals(g.J0) && aVarI.h().size() != 1) {
                throw new IllegalArgumentException("challengePassword attribute must have one value");
            }
        }
    }

    @Override // org.bouncycastle.asn1.l, org.bouncycastle.asn1.ASN1Encodable
    public ASN1Primitive c() {
        org.bouncycastle.asn1.e eVar = new org.bouncycastle.asn1.e();
        eVar.a(this.f507a);
        eVar.a(this.f508b);
        eVar.a(this.f509c);
        if (this.f510d != null) {
            eVar.a(new e1(false, 0, this.f510d));
        }
        return new z0(eVar);
    }
}

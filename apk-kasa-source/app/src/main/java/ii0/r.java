package ii0;

import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.l0;
import org.bouncycastle.asn1.z0;

/* JADX INFO: loaded from: classes8.dex */
public class r extends org.bouncycastle.asn1.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    p f78529a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    org.bouncycastle.asn1.j f78530b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    l0 f78531c;

    private r(org.bouncycastle.asn1.q qVar) {
        if (qVar.size() != 2 && qVar.size() != 3) {
            throw new IllegalArgumentException("Bad sequence size: " + qVar.size());
        }
        this.f78529a = p.g(qVar.q(0));
        this.f78530b = org.bouncycastle.asn1.j.n(qVar.q(1));
        if (qVar.size() == 3) {
            this.f78531c = l0.t(qVar.q(2));
        }
    }

    public static r g(Object obj) {
        if (obj instanceof r) {
            return (r) obj;
        }
        if (obj != null) {
            return new r(org.bouncycastle.asn1.q.n(obj));
        }
        return null;
    }

    public static r h(org.bouncycastle.asn1.w wVar, boolean z11) {
        return g(org.bouncycastle.asn1.q.o(wVar, z11));
    }

    @Override // org.bouncycastle.asn1.l, org.bouncycastle.asn1.ASN1Encodable
    public ASN1Primitive c() {
        org.bouncycastle.asn1.e eVar = new org.bouncycastle.asn1.e();
        eVar.a(this.f78529a);
        eVar.a(this.f78530b);
        l0 l0Var = this.f78531c;
        if (l0Var != null) {
            eVar.a(l0Var);
        }
        return new z0(eVar);
    }
}

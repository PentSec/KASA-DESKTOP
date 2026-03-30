package ii0;

import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.z0;

/* JADX INFO: loaded from: classes8.dex */
public class d extends org.bouncycastle.asn1.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private org.bouncycastle.asn1.m f78409a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private org.bouncycastle.asn1.s f78410b;

    private d(org.bouncycastle.asn1.q qVar) {
        if (qVar.size() == 2) {
            this.f78409a = org.bouncycastle.asn1.m.s(qVar.q(0));
            this.f78410b = org.bouncycastle.asn1.s.o(qVar.q(1));
        } else {
            throw new IllegalArgumentException("Bad sequence size: " + qVar.size());
        }
    }

    public static d h(Object obj) {
        if (obj instanceof d) {
            return (d) obj;
        }
        if (obj != null) {
            return new d(org.bouncycastle.asn1.q.n(obj));
        }
        return null;
    }

    @Override // org.bouncycastle.asn1.l, org.bouncycastle.asn1.ASN1Encodable
    public ASN1Primitive c() {
        org.bouncycastle.asn1.e eVar = new org.bouncycastle.asn1.e();
        eVar.a(this.f78409a);
        eVar.a(this.f78410b);
        return new z0(eVar);
    }

    public org.bouncycastle.asn1.m g() {
        return new org.bouncycastle.asn1.m(this.f78409a.r());
    }
}

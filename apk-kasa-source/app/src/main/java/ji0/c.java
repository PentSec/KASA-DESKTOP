package ji0;

import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.l0;
import org.bouncycastle.asn1.q;
import org.bouncycastle.asn1.z0;

/* JADX INFO: loaded from: classes8.dex */
public class c extends org.bouncycastle.asn1.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private l0 f80089a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private org.bouncycastle.asn1.j f80090b;

    private c(q qVar) {
        if (qVar.size() == 2) {
            this.f80089a = l0.t(qVar.q(0));
            this.f80090b = org.bouncycastle.asn1.j.n(qVar.q(1));
        } else {
            throw new IllegalArgumentException("Bad sequence size: " + qVar.size());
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

    @Override // org.bouncycastle.asn1.l, org.bouncycastle.asn1.ASN1Encodable
    public ASN1Primitive c() {
        org.bouncycastle.asn1.e eVar = new org.bouncycastle.asn1.e();
        eVar.a(this.f80089a);
        eVar.a(this.f80090b);
        return new z0(eVar);
    }
}

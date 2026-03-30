package ii0;

import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.z0;

/* JADX INFO: loaded from: classes8.dex */
public class c extends org.bouncycastle.asn1.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    org.bouncycastle.asn1.h f78381a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    org.bouncycastle.asn1.h f78382b;

    private c(org.bouncycastle.asn1.q qVar) {
        if (qVar.size() == 2) {
            this.f78381a = org.bouncycastle.asn1.h.q(qVar.q(0));
            this.f78382b = org.bouncycastle.asn1.h.q(qVar.q(1));
        } else {
            throw new IllegalArgumentException("Bad sequence size: " + qVar.size());
        }
    }

    public static c g(Object obj) {
        if (obj instanceof c) {
            return (c) obj;
        }
        if (obj != null) {
            return new c(org.bouncycastle.asn1.q.n(obj));
        }
        return null;
    }

    @Override // org.bouncycastle.asn1.l, org.bouncycastle.asn1.ASN1Encodable
    public ASN1Primitive c() {
        org.bouncycastle.asn1.e eVar = new org.bouncycastle.asn1.e();
        eVar.a(this.f78381a);
        eVar.a(this.f78382b);
        return new z0(eVar);
    }

    public org.bouncycastle.asn1.h h() {
        return this.f78382b;
    }

    public org.bouncycastle.asn1.h i() {
        return this.f78381a;
    }
}

package ii0;

import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.l0;
import org.bouncycastle.asn1.z0;

/* JADX INFO: loaded from: classes8.dex */
public class u extends org.bouncycastle.asn1.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    org.bouncycastle.asn1.f f78540a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    org.bouncycastle.asn1.m f78541b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    a f78542c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    l0 f78543d;

    private u(org.bouncycastle.asn1.q qVar) {
        if (qVar.size() > 4 || qVar.size() < 3) {
            throw new IllegalArgumentException("Bad sequence size: " + qVar.size());
        }
        int i11 = 0;
        this.f78540a = org.bouncycastle.asn1.f.o(qVar.q(0));
        if (qVar.size() == 4) {
            i11 = 1;
            this.f78541b = org.bouncycastle.asn1.m.s(qVar.q(1));
        }
        this.f78542c = a.h(qVar.q(i11 + 1));
        this.f78543d = l0.t(qVar.q(i11 + 2));
    }

    public static u g(Object obj) {
        if (obj instanceof u) {
            return (u) obj;
        }
        if (obj != null) {
            return new u(org.bouncycastle.asn1.q.n(obj));
        }
        return null;
    }

    public static u h(org.bouncycastle.asn1.w wVar, boolean z11) {
        return g(org.bouncycastle.asn1.q.o(wVar, z11));
    }

    @Override // org.bouncycastle.asn1.l, org.bouncycastle.asn1.ASN1Encodable
    public ASN1Primitive c() {
        org.bouncycastle.asn1.e eVar = new org.bouncycastle.asn1.e();
        eVar.a(this.f78540a);
        org.bouncycastle.asn1.m mVar = this.f78541b;
        if (mVar != null) {
            eVar.a(mVar);
        }
        eVar.a(this.f78542c);
        eVar.a(this.f78543d);
        return new z0(eVar);
    }
}

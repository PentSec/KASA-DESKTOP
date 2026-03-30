package ai0;

import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.l0;
import org.bouncycastle.asn1.q;
import org.bouncycastle.asn1.z0;

/* JADX INFO: loaded from: classes8.dex */
public class b extends org.bouncycastle.asn1.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected c f504a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected ii0.a f505b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected l0 f506c;

    protected b() {
        this.f504a = null;
        this.f505b = null;
        this.f506c = null;
    }

    public static b g(Object obj) {
        if (obj instanceof b) {
            return (b) obj;
        }
        if (obj != null) {
            return new b(q.n(obj));
        }
        return null;
    }

    @Override // org.bouncycastle.asn1.l, org.bouncycastle.asn1.ASN1Encodable
    public ASN1Primitive c() {
        org.bouncycastle.asn1.e eVar = new org.bouncycastle.asn1.e();
        eVar.a(this.f504a);
        eVar.a(this.f505b);
        eVar.a(this.f506c);
        return new z0(eVar);
    }

    public b(q qVar) {
        this.f504a = null;
        this.f505b = null;
        this.f506c = null;
        this.f504a = c.g(qVar.q(0));
        this.f505b = ii0.a.h(qVar.q(1));
        this.f506c = (l0) qVar.q(2);
    }
}

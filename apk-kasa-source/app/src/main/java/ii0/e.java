package ii0;

import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.l0;
import org.bouncycastle.asn1.z0;

/* JADX INFO: loaded from: classes8.dex */
public class e extends org.bouncycastle.asn1.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    f f78446a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    a f78447b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    l0 f78448c;

    public e(org.bouncycastle.asn1.q qVar) {
        if (qVar.size() == 3) {
            this.f78446a = f.k(qVar.q(0));
            this.f78447b = a.h(qVar.q(1));
            this.f78448c = l0.t(qVar.q(2));
        } else {
            throw new IllegalArgumentException("Bad sequence size: " + qVar.size());
        }
    }

    public static e h(Object obj) {
        if (obj instanceof e) {
            return (e) obj;
        }
        if (obj != null) {
            return new e(org.bouncycastle.asn1.q.n(obj));
        }
        return null;
    }

    @Override // org.bouncycastle.asn1.l, org.bouncycastle.asn1.ASN1Encodable
    public ASN1Primitive c() {
        org.bouncycastle.asn1.e eVar = new org.bouncycastle.asn1.e();
        eVar.a(this.f78446a);
        eVar.a(this.f78447b);
        eVar.a(this.f78448c);
        return new z0(eVar);
    }

    public f g() {
        return this.f78446a;
    }

    public a i() {
        return this.f78447b;
    }

    public l0 j() {
        return this.f78448c;
    }
}

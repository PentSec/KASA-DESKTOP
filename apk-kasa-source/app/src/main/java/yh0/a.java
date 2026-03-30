package yh0;

import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.e;
import org.bouncycastle.asn1.e1;
import org.bouncycastle.asn1.l;
import org.bouncycastle.asn1.q;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.z0;

/* JADX INFO: loaded from: classes8.dex */
public class a extends l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    b f93379a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    c f93380b;

    private a(q qVar) {
        this.f93379a = b.g(qVar.q(0));
        if (qVar.size() == 2) {
            this.f93380b = c.h((w) qVar.q(1), true);
        }
    }

    public static a g(Object obj) {
        if (obj instanceof a) {
            return (a) obj;
        }
        if (obj != null) {
            return new a(q.n(obj));
        }
        return null;
    }

    @Override // org.bouncycastle.asn1.l, org.bouncycastle.asn1.ASN1Encodable
    public ASN1Primitive c() {
        e eVar = new e();
        eVar.a(this.f93379a);
        if (this.f93380b != null) {
            eVar.a(new e1(true, 0, this.f93380b));
        }
        return new z0(eVar);
    }
}

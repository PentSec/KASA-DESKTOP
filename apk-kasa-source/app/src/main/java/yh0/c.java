package yh0;

import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.e;
import org.bouncycastle.asn1.l;
import org.bouncycastle.asn1.m;
import org.bouncycastle.asn1.n;
import org.bouncycastle.asn1.q;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.z0;

/* JADX INFO: loaded from: classes8.dex */
public class c extends l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    m f93382a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    n f93383b;

    public c(q qVar) {
        this.f93382a = (m) qVar.q(0);
        this.f93383b = (n) qVar.q(1);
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

    public static c h(w wVar, boolean z11) {
        return g(q.o(wVar, z11));
    }

    @Override // org.bouncycastle.asn1.l, org.bouncycastle.asn1.ASN1Encodable
    public ASN1Primitive c() {
        e eVar = new e();
        eVar.a(this.f93382a);
        eVar.a(this.f93383b);
        return new z0(eVar);
    }
}

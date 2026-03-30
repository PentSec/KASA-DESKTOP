package ai0;

import java.util.Enumeration;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.n;
import org.bouncycastle.asn1.q;
import org.bouncycastle.asn1.z0;

/* JADX INFO: loaded from: classes8.dex */
public class f extends org.bouncycastle.asn1.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ii0.a f517a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private n f518b;

    private f(q qVar) {
        Enumeration enumerationR = qVar.r();
        this.f517a = ii0.a.h(enumerationR.nextElement());
        this.f518b = n.n(enumerationR.nextElement());
    }

    public static f g(Object obj) {
        if (obj instanceof f) {
            return (f) obj;
        }
        if (obj != null) {
            return new f(q.n(obj));
        }
        return null;
    }

    @Override // org.bouncycastle.asn1.l, org.bouncycastle.asn1.ASN1Encodable
    public ASN1Primitive c() {
        org.bouncycastle.asn1.e eVar = new org.bouncycastle.asn1.e();
        eVar.a(this.f517a);
        eVar.a(this.f518b);
        return new z0(eVar);
    }
}

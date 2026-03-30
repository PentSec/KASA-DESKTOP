package uj0;

import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.q;
import org.bouncycastle.asn1.z0;

/* JADX INFO: loaded from: classes8.dex */
public class i extends org.bouncycastle.asn1.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final org.bouncycastle.asn1.j f90900a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ii0.a f90901b;

    public i(ii0.a aVar) {
        this.f90900a = new org.bouncycastle.asn1.j(0L);
        this.f90901b = aVar;
    }

    public static final i g(Object obj) {
        if (obj instanceof i) {
            return (i) obj;
        }
        if (obj != null) {
            return new i(q.n(obj));
        }
        return null;
    }

    @Override // org.bouncycastle.asn1.l, org.bouncycastle.asn1.ASN1Encodable
    public ASN1Primitive c() {
        org.bouncycastle.asn1.e eVar = new org.bouncycastle.asn1.e();
        eVar.a(this.f90900a);
        eVar.a(this.f90901b);
        return new z0(eVar);
    }

    public ii0.a h() {
        return this.f90901b;
    }

    private i(q qVar) {
        this.f90900a = org.bouncycastle.asn1.j.n(qVar.q(0));
        this.f90901b = ii0.a.h(qVar.q(1));
    }
}

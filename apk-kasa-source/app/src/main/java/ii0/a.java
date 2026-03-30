package ii0;

import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.z0;

/* JADX INFO: loaded from: classes8.dex */
public class a extends org.bouncycastle.asn1.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private org.bouncycastle.asn1.m f78362a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ASN1Encodable f78363b;

    public a(org.bouncycastle.asn1.m mVar) {
        this.f78362a = mVar;
    }

    public static a h(Object obj) {
        if (obj instanceof a) {
            return (a) obj;
        }
        if (obj != null) {
            return new a(org.bouncycastle.asn1.q.n(obj));
        }
        return null;
    }

    public static a i(org.bouncycastle.asn1.w wVar, boolean z11) {
        return h(org.bouncycastle.asn1.q.o(wVar, z11));
    }

    @Override // org.bouncycastle.asn1.l, org.bouncycastle.asn1.ASN1Encodable
    public ASN1Primitive c() {
        org.bouncycastle.asn1.e eVar = new org.bouncycastle.asn1.e();
        eVar.a(this.f78362a);
        ASN1Encodable aSN1Encodable = this.f78363b;
        if (aSN1Encodable != null) {
            eVar.a(aSN1Encodable);
        }
        return new z0(eVar);
    }

    public org.bouncycastle.asn1.m g() {
        return this.f78362a;
    }

    public ASN1Encodable j() {
        return this.f78363b;
    }

    public a(org.bouncycastle.asn1.m mVar, ASN1Encodable aSN1Encodable) {
        this.f78362a = mVar;
        this.f78363b = aSN1Encodable;
    }

    private a(org.bouncycastle.asn1.q qVar) {
        if (qVar.size() >= 1 && qVar.size() <= 2) {
            this.f78362a = org.bouncycastle.asn1.m.s(qVar.q(0));
            this.f78363b = qVar.size() == 2 ? qVar.q(1) : null;
        } else {
            throw new IllegalArgumentException("Bad sequence size: " + qVar.size());
        }
    }
}

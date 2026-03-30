package gi0;

import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.l;
import org.bouncycastle.asn1.m;
import org.bouncycastle.asn1.q;
import org.bouncycastle.asn1.z0;

/* JADX INFO: loaded from: classes8.dex */
public class a extends l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private m f76655a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ASN1Encodable f76656b;

    public a(m mVar, ASN1Encodable aSN1Encodable) {
        this.f76655a = mVar;
        this.f76656b = aSN1Encodable;
    }

    public static a g(Object obj) {
        if (obj instanceof a) {
            return (a) obj;
        }
        if (obj != null) {
            return new a(q.n(obj));
        }
        throw new IllegalArgumentException("null value in getInstance()");
    }

    @Override // org.bouncycastle.asn1.l, org.bouncycastle.asn1.ASN1Encodable
    public ASN1Primitive c() {
        org.bouncycastle.asn1.e eVar = new org.bouncycastle.asn1.e();
        eVar.a(this.f76655a);
        eVar.a(this.f76656b);
        return new z0(eVar);
    }

    public m h() {
        return this.f76655a;
    }

    public ASN1Encodable i() {
        return this.f76656b;
    }

    private a(q qVar) {
        this.f76655a = (m) qVar.q(0);
        this.f76656b = qVar.q(1);
    }
}

package ai0;

import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.m;
import org.bouncycastle.asn1.q;
import org.bouncycastle.asn1.s;
import org.bouncycastle.asn1.z0;

/* JADX INFO: loaded from: classes8.dex */
public class a extends org.bouncycastle.asn1.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private m f502a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private s f503b;

    public a(q qVar) {
        this.f502a = (m) qVar.q(0);
        this.f503b = (s) qVar.q(1);
    }

    public static a i(Object obj) {
        if (obj == null || (obj instanceof a)) {
            return (a) obj;
        }
        if (obj instanceof q) {
            return new a((q) obj);
        }
        throw new IllegalArgumentException("unknown object in factory: " + obj.getClass().getName());
    }

    @Override // org.bouncycastle.asn1.l, org.bouncycastle.asn1.ASN1Encodable
    public ASN1Primitive c() {
        org.bouncycastle.asn1.e eVar = new org.bouncycastle.asn1.e();
        eVar.a(this.f502a);
        eVar.a(this.f503b);
        return new z0(eVar);
    }

    public m g() {
        return this.f502a;
    }

    public s h() {
        return this.f503b;
    }
}

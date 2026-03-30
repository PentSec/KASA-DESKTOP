package ph0;

import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.l;
import org.bouncycastle.asn1.m;
import org.bouncycastle.asn1.q;
import org.bouncycastle.asn1.z0;

/* JADX INFO: loaded from: classes8.dex */
public class e extends l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private m f86588a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private m f86589b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private m f86590c;

    public e(m mVar, m mVar2) {
        this.f86588a = mVar;
        this.f86589b = mVar2;
        this.f86590c = null;
    }

    public static e i(Object obj) {
        if (obj instanceof e) {
            return (e) obj;
        }
        if (obj != null) {
            return new e(q.n(obj));
        }
        return null;
    }

    @Override // org.bouncycastle.asn1.l, org.bouncycastle.asn1.ASN1Encodable
    public ASN1Primitive c() {
        org.bouncycastle.asn1.e eVar = new org.bouncycastle.asn1.e();
        eVar.a(this.f86588a);
        eVar.a(this.f86589b);
        m mVar = this.f86590c;
        if (mVar != null) {
            eVar.a(mVar);
        }
        return new z0(eVar);
    }

    public m g() {
        return this.f86589b;
    }

    public m h() {
        return this.f86590c;
    }

    public m j() {
        return this.f86588a;
    }

    public e(m mVar, m mVar2, m mVar3) {
        this.f86588a = mVar;
        this.f86589b = mVar2;
        this.f86590c = mVar3;
    }

    public e(q qVar) {
        this.f86588a = (m) qVar.q(0);
        this.f86589b = (m) qVar.q(1);
        if (qVar.size() > 2) {
            this.f86590c = (m) qVar.q(2);
        }
    }
}

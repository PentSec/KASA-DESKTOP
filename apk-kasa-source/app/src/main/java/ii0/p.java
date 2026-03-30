package ii0;

import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.z0;

/* JADX INFO: loaded from: classes8.dex */
public class p extends org.bouncycastle.asn1.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final o[] f78524a;

    public p(o oVar) {
        this.f78524a = new o[]{oVar};
    }

    public static p g(Object obj) {
        if (obj instanceof p) {
            return (p) obj;
        }
        if (obj != null) {
            return new p(org.bouncycastle.asn1.q.n(obj));
        }
        return null;
    }

    public static p h(org.bouncycastle.asn1.w wVar, boolean z11) {
        return g(org.bouncycastle.asn1.q.o(wVar, z11));
    }

    @Override // org.bouncycastle.asn1.l, org.bouncycastle.asn1.ASN1Encodable
    public ASN1Primitive c() {
        return new z0(this.f78524a);
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        String strD = org.bouncycastle.util.i.d();
        stringBuffer.append("GeneralNames:");
        stringBuffer.append(strD);
        for (int i11 = 0; i11 != this.f78524a.length; i11++) {
            stringBuffer.append("    ");
            stringBuffer.append(this.f78524a[i11]);
            stringBuffer.append(strD);
        }
        return stringBuffer.toString();
    }

    private p(org.bouncycastle.asn1.q qVar) {
        this.f78524a = new o[qVar.size()];
        for (int i11 = 0; i11 != qVar.size(); i11++) {
            this.f78524a[i11] = o.g(qVar.q(i11));
        }
    }
}

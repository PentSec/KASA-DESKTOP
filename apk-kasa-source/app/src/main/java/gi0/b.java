package gi0;

import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.b1;
import org.bouncycastle.asn1.l;
import org.bouncycastle.asn1.m;
import org.bouncycastle.asn1.s;
import org.bouncycastle.asn1.z0;

/* JADX INFO: loaded from: classes8.dex */
public class b extends l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private s f76657a;

    public b(m mVar, ASN1Encodable aSN1Encodable) {
        org.bouncycastle.asn1.e eVar = new org.bouncycastle.asn1.e();
        eVar.a(mVar);
        eVar.a(aSN1Encodable);
        this.f76657a = new b1(new z0(eVar));
    }

    public static b h(Object obj) {
        if (obj instanceof b) {
            return (b) obj;
        }
        if (obj != null) {
            return new b(s.o(obj));
        }
        return null;
    }

    @Override // org.bouncycastle.asn1.l, org.bouncycastle.asn1.ASN1Encodable
    public ASN1Primitive c() {
        return this.f76657a;
    }

    public a g() {
        if (this.f76657a.size() == 0) {
            return null;
        }
        return a.g(this.f76657a.r(0));
    }

    public a[] i() {
        int size = this.f76657a.size();
        a[] aVarArr = new a[size];
        for (int i11 = 0; i11 != size; i11++) {
            aVarArr[i11] = a.g(this.f76657a.r(i11));
        }
        return aVarArr;
    }

    public boolean j() {
        return this.f76657a.size() > 1;
    }

    private b(s sVar) {
        this.f76657a = sVar;
    }

    public b(a[] aVarArr) {
        this.f76657a = new b1(aVarArr);
    }
}
